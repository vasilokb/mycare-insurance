import { BuildEnv, BuildPaths, buildWebpack } from '@packages/build-config';
import webpack from 'webpack';
import path from 'path';
import dotenv from 'dotenv';

import sharedPackageJson from '@packages/shared/package.json';
import packageJson from './package.json';

dotenv.config({
  path: path.resolve(__dirname, '..', '..', '.env'),
});

export default (env: BuildEnv): webpack.Configuration => {
  const mode = env.mode || 'development';
  const PORT = env.port || 3003; // Auth default port
  const isDev = mode === 'development';

  const paths: BuildPaths = {
    entry: path.resolve(
      __dirname,
      'src',
      `index${process.env.NO_MODULE_FEDERATION ? '.dev' : ''}.tsx`
    ),
    build: path.resolve(__dirname, '..', '..', 'build', 'auth'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };

  const config: webpack.Configuration = buildWebpack({
    mode,
    paths,
    port: PORT,
    isDev,
  });

  // Override CSS loader - disable modules for index.css (global Tailwind styles)
  const cssRuleIndex = config.module.rules.findIndex(
    (rule) =>
      rule && typeof rule === 'object' && 'test' in rule && rule.test.toString().includes('css')
  );

  if (cssRuleIndex !== -1) {
    config.module.rules[cssRuleIndex] = {
      test: /\.(sc|sa|c)ss$/i,
      use: [
        isDev ? 'style-loader' : 'mini-css-extract-plugin/loader',
        {
          loader: 'css-loader',
          options: {
            modules: {
              auto: (resPath: string) => Boolean(resPath.includes('.module.')),
              localIdentName: isDev ? '[path][name]__[local]--[hash:base64:5]' : '[hash:base64:8]',
            },
          },
        },
        {
          loader: 'sass-loader',
          options: {
            implementation: require('sass'),
          },
        },
      ],
    };
  }

  // Exclude qrcode.react from packageJson spread to avoid override
  const { 'qrcode.react': _, ...authDepsWithoutQRCode } = packageJson.dependencies;

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'auth',
      filename: 'remoteEntry.js',
      exposes: {
        './Router': './src/router/routerConfig.tsx',
      },
      shared: {
        ...authDepsWithoutQRCode,
        ...sharedPackageJson.dependencies,
        react: {
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react'],
        },
        'react-router-dom': {
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react-router-dom'],
        },
        'react-dom': {
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react-dom'],
        },
        'qrcode.react': {
          singleton: true,
          requiredVersion: '^4.1.0',
          strictVersion: false,
        },
        'lucide-react': {
          singleton: true,
          requiredVersion: packageJson.dependencies['lucide-react'],
        },
      },
    })
  );

  return config;
};
