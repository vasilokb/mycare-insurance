import { IIndividual } from '../user';
import { create } from 'zustand';

interface IAuthStore {
  user: IIndividual | null;

  setUser: (data: Partial<IIndividual> | null) => void;
}

export const useAuthStore = create<IAuthStore>((use) => ({
  user: null,

  setUser(data) {
    return use((state) => {
      if (data === null) return { ...state, user: null };
      return { ...state, user: { ...(state.user ?? {}), ...data } as IIndividual | null };
    });
  },
}));
