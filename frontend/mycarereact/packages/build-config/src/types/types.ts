export interface BuildPaths {
  entry: string;
  html: string;
  public: string;
  output: string;
  src: string;
  devServerWatchFiles?: string;
}

export type BuildMode = 'production' | 'development';
export type BuildPlatform = 'mobile' | 'desktop';

export interface BuildOptions {
  port: number;
  paths: BuildPaths;
  mode: BuildMode;
  platform: BuildPlatform;
  analyzer?: boolean;
}

export interface BuildEnv {
  mode: BuildMode;
  port: number;
  platform: BuildPlatform;
  analyzer: boolean;
  FEATURE_TOGGLE_REMOTE_URL?: string;
  ADMIN_PANEL_REMOTE_URL?: string;
  AUTH_REMOTE_URL?: string;
  NAVIGATION_REMOTE_URL?: string;
  PRIVATE_CABINET_REMOTE_URL?: string;
  INSURANCE_REMOTE_URL?: string;
}
