import { create } from 'zustand';
import { IIndividual } from './types';

export interface IUserStore {
  users: IIndividual[];

  setUsers: (data: IIndividual[]) => void;
  updateUsers: (id: IIndividual['userId'], data: Partial<IIndividual>) => void;
}

export const useUsersStore = create<IUserStore>((use) => ({
  users: [],

  // setUsers: (users) => use((state) => ({ ...state, users })),
  setUsers: use,

  updateUsers: (id, data) =>
    use((state) => ({
      ...state,
      users: [...state.users].map((user) =>
        user?.userId === id ? { ...user, ...data } : user
      ),
    })),
}));
