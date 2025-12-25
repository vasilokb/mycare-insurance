import { useTypedDispatch, useTypedSelector } from 'shared/types';
import { TUserEntity } from '../types';
import { setUser } from '../slice';

export const useUsers = () => {
  const user = useTypedSelector((s) => s.user)?.user ?? null;
  const dispatch = useTypedDispatch();

  const onUpdateUser = (data: Partial<TUserEntity>) => {
    dispatch(setUser(data));
  };

  const onClearUser = () => {
    dispatch(setUser(null));
  };

  return { user, onUpdateUser, onClearUser };
};
