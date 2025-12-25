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
  const PORT = env.port || 3005;

  const isDev = mode === 'development';

  const paths: BuildPaths = {
    entry: path.resolve(
      __dirname,
      'src',
      `index${process.env.NO_MODULE_FEDERATION ? '.dev' : ''}.tsx`
    ),
    build: path.resolve(__dirname, '..', '..', 'build', 'private-cabinet'),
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

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'private_cabinet',
      filename: 'remoteEntry.js',
      exposes: {
        './Router': './src/app/routerConfig.tsx',
        './Store': './src/app/store.ts',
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
