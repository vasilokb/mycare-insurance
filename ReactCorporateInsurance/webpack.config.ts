import webpack from 'webpack';
import path from 'path';
import packageJson from './package.json';
import { BuildEnv, BuildPaths } from './configs/build/types/config';
import { buildWebpackConfig } from './configs/build/buildWebpackConfig';

export default (env: BuildEnv): webpack.Configuration => {
  const paths: BuildPaths = {
    entry: path.resolve(__dirname, 'src', 'index.tsx'),
    build: path.resolve(__dirname, 'build'),
    html: path.resolve(__dirname, 'public', 'index.html'),
    src: path.resolve(__dirname, 'src'),
    public: path.resolve(__dirname, 'public'),
  };

  const mode = env.mode || 'development';
  const PORT = env.port || 3007;

  const isDev = mode === 'development';

  const config: webpack.Configuration = buildWebpackConfig({
    mode,
    paths,
    isDev,
    port: PORT,
    // publicPath: isDev ? 'http://localhost:3007' : '', // ?
  });

  config.plugins.push(
    new webpack.container.ModuleFederationPlugin({
      name: 'corporate_insurance',
      filename: 'remoteEntry.js',
      exposes: {
        './Router': './src/router/routerConfig.tsx',
      },
      shared: {
        ...packageJson.dependencies,
        react: {
          singleton: true,
          requiredVersion: packageJson.dependencies['react'],
        },
        'react-router-dom': {
          singleton: true,
          requiredVersion: packageJson.dependencies['react-router-dom'],
        },
        'react-dom': {
          singleton: true,
          requiredVersion: packageJson.dependencies['react-dom'],
        },
        '@material-ui/core': {
          singleton: true,
          requiredVersion: packageJson.dependencies['@mui/material'],
        },
      },
    })
  );

  return config;
};
