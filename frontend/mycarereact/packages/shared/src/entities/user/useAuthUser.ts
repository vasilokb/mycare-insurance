import { useEffect } from 'react';
import { lsKeys } from '../../consts';
import { useTypedDispatch, useTypedSelector } from '../../types';
import { authApiSlice } from '../auth';
import { userEndpoints } from './api';
import { setUser } from './slice';
import { TUserEntity } from './types';
import { tokenService } from '@packages/shared/src/lib/tokenService';
import { useRefreshMutation } from '@packages/shared/src/entities/auth';

export const useAuthUser = () => {
  const { authUser, userRole } = useTypedSelector((s) => s.user);
  const dispatch = useTypedDispatch();
  const [refresh] = useRefreshMutation();

  const onGetUser = async (userId?: string) => {
    const id = userId ?? localStorage.getItem(lsKeys.userId);
    if (!id) return null;

    try {
      const response = await dispatch(userEndpoints.getUser.initiate(id));
      if ('data' in response) {
        dispatch(setUser(response.data));
      }
      return response.data;
    } catch (error) {
      console.error('Ошибка при получении пользователя:', error);
      return null;
    }
  };

  useEffect(() => {
    const initAuth = async () => {
      try {
        // Делаем запрос на рефреш — рефреш токен придёт с cookie
        const res = await refresh().unwrap();

        if (res?.jwtToken) {
          tokenService.setAccessToken(res.jwtToken);
          console.info('аксесс токен обновлён');
        }
      } catch {
        tokenService.clearAccessToken();
        console.warn('Не удалось обновить токен, пользователь не авторизован');
      }

      await onGetUser();
    };

    initAuth();
  }, []);

  const onUpdateUser = async (userData: TUserEntity) => {
    try {
      const response = await dispatch(userEndpoints.updateUser.initiate(userData));
      if ('data' in response) {
        dispatch(setUser(response.data));
      }
    } catch (error) {
      console.error('Ошибка при обновлении пользователя:', error);
    }
  };

  const onUpdateUserPassport = async (userData: any) => {
    try {
      const response = await dispatch(userEndpoints.updateUserPassport.initiate(userData));
      if ('data' in response) {
        dispatch(setUser({ passport: response.data }));
      }
    } catch (error) {
      console.error('Ошибка при обновлении паспорта:', error);
    }
  };

  const logOut = async () => {
    try {
      await dispatch(authApiSlice.endpoints.logout.initiate());
      tokenService.clearAccessToken();
      localStorage.removeItem(lsKeys.userId);
      dispatch(setUser(null));
    } catch (error) {
      console.error('Ошибка при выходе:', error);
    }
  };

  return { authUser, userRole, onGetUser, onUpdateUser, onUpdateUserPassport, logOut };
};
