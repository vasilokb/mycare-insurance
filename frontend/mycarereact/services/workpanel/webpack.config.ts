import webpack from 'webpack';
import path from 'node:path';

import dotenv from 'dotenv';

import { BuildEnv, BuildPaths, buildWebpack } from '@packages/build-config';
import sharedPackageJson from '@packages/shared/package.json';
import packageJson from './package.json';

dotenv.config({
  path: path.resolve(__dirname, '..', '..', '.env'),
});

export default (env: BuildEnv): webpack.Configuration => {
  const mode = env.mode || 'development';
  const PORT = env.port || 3009;

  const isDev = mode === 'development';

  const paths: BuildPaths = {
    entry: path.resolve(
      __dirname,
      'src',
      `index${process.env.NO_MODULE_FEDERATION ? '.dev' : ''}.tsx`
    ),
    build: path.resolve(__dirname, '..', '..', 'build', 'workpanel'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };

  const config: webpack.Configuration = buildWebpack({
    mode,
    paths,
    isDev,
    port: PORT,
  });

  config.output = {
    ...config.output,
    publicPath: 'auto', // Фиксит /undefined/; для Docker: 'http://0.0.0.0:3009/'
  };

  if (process.env.NO_MODULE_FEDERATION) {
    console.warn('Module Federation disabled — check .env');
  }

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'workpanel',
      filename: 'remoteEntry.js',
      exposes: {
        './Router': './src/router/routerConfig.tsx',
      },
      shared: {
        ...packageJson.dependencies,
        ...sharedPackageJson.dependencies,
        react: {
          singleton: true,
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react'],
        },
        'react-router-dom': {
          singleton: true,
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react-router-dom'],
        },
        'react-dom': {
          singleton: true,
          eager: true,
          requiredVersion: sharedPackageJson.dependencies['react-dom'],
        },
      },
    })
  );

  return config;
};
