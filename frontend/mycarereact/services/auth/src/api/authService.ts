import apiClient from './client';
import {
  AuthorizeRequest,
  AuthorizeResponse,
  AuthorizePhoneRequest,
  RefreshTokenResponse,
  MessageResponse,
} from '../types/api';
import { tokenStorage } from '../utils/tokenStorage';

export const authService = {
  /**
   * Login with email and password
   * POST /api/v1/user-service/auth
   */
  async login(credentials: AuthorizeRequest, timezone?: number): Promise<AuthorizeResponse> {
    const response = await apiClient.post<AuthorizeResponse>(
      '/api/v1/user-service/auth',
      credentials,
      {
        headers: timezone !== undefined ? { 'X-User-TimeZone': timezone } : undefined,
      }
    );

    const { jwtToken, tokenLifetime, user, userRole } = response.data;

    tokenStorage.setToken(jwtToken);
    tokenStorage.setTokenExpiry(tokenLifetime);
    tokenStorage.setUser({ ...user, role: userRole });

    return response.data;
  },

  /**
   * Login with phone and password
   * POST /api/v1/user-service/auth/phone
   */
  async loginByPhone(
    credentials: AuthorizePhoneRequest,
    timezone?: number
  ): Promise<AuthorizeResponse> {
    const response = await apiClient.post<AuthorizeResponse>(
      '/api/v1/user-service/auth/phone',
      credentials,
      {
        headers: timezone !== undefined ? { 'X-User-TimeZone': timezone } : undefined,
      }
    );

    const { jwtToken, tokenLifetime, user, userRole } = response.data;

    tokenStorage.setToken(jwtToken);
    tokenStorage.setTokenExpiry(tokenLifetime);
    tokenStorage.setUser({ ...user, role: userRole });

    return response.data;
  },

  /**
   * Refresh access token
   * POST /api/v1/user-service/auth/refresh
   */
  async refreshToken(timezone?: number): Promise<RefreshTokenResponse> {
    const response = await apiClient.post<RefreshTokenResponse>(
      '/api/v1/user-service/auth/refresh',
      {},
      {
        headers: timezone !== undefined ? { 'X-User-TimeZone': timezone } : undefined,
      }
    );

    const { accessToken, expiresIn } = response.data;
    tokenStorage.setToken(accessToken);
    tokenStorage.setTokenExpiry(expiresIn);

    return response.data;
  },

  /**
   * Logout user
   * POST /api/v1/user-service/auth/logout
   */
  async logout(): Promise<void> {
    try {
      await apiClient.post('/api/v1/user-service/auth/logout');
    } finally {
      tokenStorage.clear();
    }
  },

  /**
   * Restore password by email
   * POST /api/v1/user-service/auth/restore-password
   */
  async restorePassword(email: string): Promise<MessageResponse> {
    const response = await apiClient.post<MessageResponse>(
      '/api/v1/user-service/auth/restore-password',
      null,
      {
        params: { email },
      }
    );
    return response.data;
  },

  /**
   * Check if user is authenticated
   */
  isAuthenticated(): boolean {
    return tokenStorage.hasToken();
  },

  /**
   * Get current user from storage
   */
  getCurrentUser<T>(): T | null {
    return tokenStorage.getUser<T>();
  },
};

export default authService;
