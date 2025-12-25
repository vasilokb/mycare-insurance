import { BuildEnv, BuildPaths, buildWebpack } from '@packages/build-config';
import webpack from 'webpack';
import path from 'path';

import sharedPackageJson from '@packages/shared/package.json';
import packageJson from './package.json';

export default (env: BuildEnv): webpack.Configuration => {
  const mode = env.mode || 'development';
  const PORT = env.port || 3003;
  const isDev = mode === 'development';

  const paths: BuildPaths = {
    entry: path.resolve(__dirname, 'src', `index.${isDev ? 'dev.' : ''}tsx`),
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

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'auth',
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
