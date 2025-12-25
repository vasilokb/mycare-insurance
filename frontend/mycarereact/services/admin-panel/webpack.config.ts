import { BuildEnv, BuildPaths, buildWebpack } from '@packages/build-config';
import path from 'path';
import webpack from 'webpack';
import dotenv from 'dotenv';

import sharedPackageJson from '@packages/shared/package.json';
import packageJson from './package.json';

dotenv.config({
  path: path.resolve(__dirname, '..', '..', '.env'),
});

export default (env: BuildEnv): webpack.Configuration => {
  const paths: BuildPaths = {
    entry: path.resolve(
      __dirname,
      'src',
      `index${process.env.NO_MODULE_FEDERATION ? '.dev' : ''}.tsx`
    ),
    build: path.resolve(__dirname, '..', '..', 'build', 'admin-panel'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };

  const mode = env.mode || 'development';
  const PORT = env.port || 3008;

  const isDev = mode === 'development';

  const config: webpack.Configuration = buildWebpack({
    mode,
    paths,
    isDev,
    port: PORT,
    // publicPath: isDev ? 'http://localhost:3004' : '', // ?
  });

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'admin_panel',
      filename: 'remoteEntry.js',
      exposes: {
        './Router': './src/router/routerConfig.tsx',
      },
      shared: {
        ...packageJson.dependencies,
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
      },
    })
  );

  return config;
};
