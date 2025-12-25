export function storage<T>(key: string) {
  const onSetNewValue = (newValue: T) => {
    const valueAsString = JSON.stringify(newValue);
    localStorage.setItem(key, valueAsString);
  };

  const onGetValue = (): T | null => {
    const valueFromStorage = localStorage.getItem(key);
    return valueFromStorage ? (JSON.parse(valueFromStorage) as T) : null;
  };

  const onDeleteValue = () => {
    localStorage.removeItem(key);
  };

  return { set: onSetNewValue, get: onGetValue, delete: onDeleteValue };
}
