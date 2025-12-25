export type BuildMode = 'production' | 'development';

export interface BuildPaths {
  entry: string;
  build: string;
  html: string;
  src: string;
  public: string;
  devServerWatchFiles: string;
}

export interface BuildEnv {
  mode: BuildMode;
  port: number;
  FEATURE_TOGGLE_REMOTE_URL?: string;
  ADMIN_PANEL_REMOTE_URL?: string;
  AUTH_REMOTE_URL?: string;
  NAVIGATION_REMOTE_URL?: string;
  PRIVATE_CABINET_REMOTE_URL?: string;
  INSURANCE_REMOTE_URL?: string;
  HEADER_REMOTE_URL?: string;
  HOST_REMOTE_URL?: string;
  CORPORATE_INSURANCE_REMOTE_URL?: string;
}

export interface BuildOptions {
  mode: BuildMode;
  paths: BuildPaths;
  isDev: boolean;
  port: number;
  publicPath?: string;
}
