import * as Keychain from 'react-native-keychain';

export const useTokens = () => {
  const setTokens = async (userId: string, token: string) => {
    await Keychain.setGenericPassword(userId, token, {
      service: process.env.AUTH_KEY,
    });
  };

  const getTokens = async (): Promise<Keychain.UserCredentials | null> => {
    const credentials = await Keychain.getGenericPassword({
      service: process.env.AUTH_KEY,
    });

    return !!credentials ? credentials : null;
  };

  const clearTokens = async () => {
    await Keychain.resetGenericPassword({
      service: process.env.AUTH_KEY,
    });
  };

  return { setTokens, getTokens, clearTokens };
};
