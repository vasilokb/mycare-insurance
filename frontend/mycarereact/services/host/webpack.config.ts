import webpack from 'webpack';
import path from 'node:path';
import { BuildPaths, buildWebpack, BuildEnv } from '@packages/build-config';
import dotenv from 'dotenv';

import sharedPackageJson from '@packages/shared/package.json';
import packageJson from './package.json';

dotenv.config({
  path: path.resolve(__dirname, '..', '..', '.env'),
});

export default (env: BuildEnv): webpack.Configuration => {
  const paths: BuildPaths = {
    entry: path.resolve(__dirname, 'src', 'index.tsx'),
    build: path.resolve(__dirname, '..', '..', 'build', 'host'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };
  const mode = env.mode || 'development';
  const PORT = env.port || 3000;

  const isDev = mode === 'development';
  const HEADER_REMOTE_URL = !isDev ? process.env.HTTP_HEADER : 'http://localhost:3006';
  const AUTH_REMOTE_URL = !isDev ? process.env.HTTP_AUTH : 'http://localhost:3003';
  const PRIVATE_CABINET_REMOTE_URL = !isDev ? process.env.HTTP_PRIVATE_CABINET : 'http://localhost:3005';
  const INSURANCE_REMOTE_URL = !isDev ? process.env.HTTP_INSURANCE : 'http://localhost:3004';
  const CORPORATE_INSURANCE_REMOTE_URL = !isDev ? process.env.HTTP_CORPORATE_INSURANCE : 'http://localhost:3007';
  const ADMIN_PANEL_REMOTE_URL = !isDev ? process.env.HTTP_ADMIN_PANEL : 'http://localhost:3008';
  const WORK_PANEL_REMOTE_URL = !isDev ? process.env.HTTP_WORK_PANEL : 'http://localhost:3009';

  const config: webpack.Configuration = buildWebpack({
    port: PORT,
    mode,
    paths,
    isDev: mode === 'development',
  });

  config.plugins.unshift(
    new webpack.container.ModuleFederationPlugin({
      name: 'host',
      filename: 'remoteEntry.js',
      remotes: {
        header: `header@${HEADER_REMOTE_URL}/remoteEntry.js`,
        adminPanel: `admin_panel@${ADMIN_PANEL_REMOTE_URL}/remoteEntry.js`,
        insurance: `insurance@${INSURANCE_REMOTE_URL}/remoteEntry.js`,
        corporateInsurance: `corporate_insurance@${CORPORATE_INSURANCE_REMOTE_URL}/remoteEntry.js`,
        auth: `auth@${AUTH_REMOTE_URL}/remoteEntry.js`,
        privateCabinet: `private_cabinet@${PRIVATE_CABINET_REMOTE_URL}/remoteEntry.js`,
        workPanel: `workpanel@${WORK_PANEL_REMOTE_URL}/remoteEntry.js`,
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
