export function useSessionStorage<T>(key: string) {
  const onSetNewValue = (newValue: T) => {
    try {
      const valueAsString = JSON.stringify(newValue);
      sessionStorage.setItem(key, valueAsString);
    } catch (error) {
      console.error('Ошибка при сериализации данных:', error);
    }
  };

  const onGetValue = (): T | null => {
    const valueFromStorage = sessionStorage.getItem(key);
    return valueFromStorage ? (JSON.parse(valueFromStorage) as T) : null;
  };

  const onDeleteValue = () => {
    sessionStorage.removeItem(key);
  };

  return { set: onSetNewValue, get: onGetValue, delete: onDeleteValue };
}
