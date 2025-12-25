import { IIndividual } from '@/entities/user';
import { useAuthStore } from '../store';
import { IAuthResponse } from '../types';
import { useTokens } from './useTokens';

export const useAuth = () => {
  const { user, setUser } = useAuthStore();
  const { setTokens, clearTokens } = useTokens();

  const onLogin = async (data: Partial<IIndividual>) => {
    try {
      const response = {
        tokens: {
          access_token: '@mycare/test/access_token',
          refresh_token: '@mycare/test/refresh_token',
        },
        user: data,
      } as IAuthResponse;

      if (!response) {
        throw new Error('Ошибка входа');
      }

      setUser(data);
      await setTokens(response.user.userId, response.tokens.access_token);
    } catch (error) {
      throw error;
    }
  };

  const onLogout = async () => {
    await clearTokens();
    setUser(null);
  };

  const updateUser = async (data: Partial<IIndividual> | null) => {
    setUser(data);
  };

  return { user, updateUser, onLogin, onLogout };
};
