import { type BuildOptions } from './types/config';
import type { Configuration as DevServerConfiguration } from 'webpack-dev-server';

export function buildDevServer(options: BuildOptions): DevServerConfiguration {
  return {
    port: options.port,
    open: true,
    // если раздавать статику через nginx то надо делать проксирование на index.html (смотри Улби.тв видео по деплою на nginx)
    historyApiFallback: true,
    hot: true,
    // liveReload: true,
    // devMiddleware: {
    //   writeToDisk: true,
    // },
    // watchFiles: ['src/**/*'],
  };
}
