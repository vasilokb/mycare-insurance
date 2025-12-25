import webpack from 'webpack';
import path from 'path';

import { BuildEnv, BuildPaths, buildWebpack } from '@packages/build-config';

import packageJson from './package.json';
import sharedPackageJson from '@packages/shared/package.json';

export default (env: BuildEnv): webpack.Configuration => {
  const paths: BuildPaths = {
    entry: path.resolve(__dirname, 'src', 'index.tsx'),
    build: path.resolve(__dirname, '..', '..', 'build', 'header'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };

  const mode = env.mode || 'development';

  const config: webpack.Configuration = buildWebpack({
    mode,
    paths,
    isDev: mode === 'development',
    port: env.port || 3006,
  });

  config.output = {
    ...config.output,
    publicPath: 'auto', // Auto-detect для dev (фиксит /undefined/); для prod: '/build/header/'
  };

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'header',
      filename: 'remoteEntry.js',
      exposes: {
        './Header': './src/app/Header.tsx',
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
