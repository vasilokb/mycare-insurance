import { createContext, useContext, useState, useEffect, ReactNode } from 'react';
import { BaseUser } from '../types/api';
import authService from '../api/authService';
import { tokenStorage } from '../utils/tokenStorage';

interface AuthContextValue {
  user: (BaseUser & { role?: string }) | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  login: (email: string, password: string) => Promise<void>;
  logout: () => Promise<void>;
  setUser: (user: BaseUser & { role?: string }) => void;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

interface AuthProviderProps {
  children: ReactNode;
}

export const AuthProvider = ({ children }: AuthProviderProps) => {
  const [user, setUserState] = useState<(BaseUser & { role?: string }) | null>(null);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const storedUser = authService.getCurrentUser<BaseUser & { role?: string }>();
    if (storedUser && authService.isAuthenticated()) {
      setUserState(storedUser);
    }
    setIsLoading(false);
  }, []);

  const login = async (email: string, password: string): Promise<void> => {
    const response = await authService.login({ email, password });
    setUserState({ ...response.user, role: response.userRole });
  };

  const logout = async (): Promise<void> => {
    await authService.logout();
    setUserState(null);
  };

  const setUser = (newUser: BaseUser & { role?: string }): void => {
    setUserState(newUser);
    tokenStorage.setUser(newUser);
  };

  return (
    <AuthContext.Provider
      value={{
        user,
        isAuthenticated: !!user && authService.isAuthenticated(),
        isLoading,
        login,
        logout,
        setUser,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = (): AuthContextValue => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider');
  }
  return context;
};
