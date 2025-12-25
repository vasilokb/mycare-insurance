import { renderHook } from '@testing-library/react';
import { UseFormGetValues } from 'react-hook-form';
import { useSaveFormValuesToSessionStorage } from '../useSaveFormValuesToSessionStorage';

// Мокаем sessionStorage
const mockSessionStorage = (() => {
  let store: Record<string, string> = {};

  return {
    getItem(key: string) {
      return store[key] || null;
    },
    setItem(key: string, value: string) {
      store[key] = value.toString();
    },
    clear() {
      store = {};
    },
    removeItem(key: string) {
      delete store[key];
    },
  };
})();

// Мокаем window.addEventListener и removeEventListener
const originalAddEventListener = window.addEventListener;
const originalRemoveEventListener = window.removeEventListener;

beforeAll(() => {
  Object.defineProperty(window, 'sessionStorage', {
    value: mockSessionStorage,
  });

  window.addEventListener = jest.fn();
  window.removeEventListener = jest.fn();
});

afterEach(() => {
  (window.addEventListener as jest.Mock).mockClear();
  (window.removeEventListener as jest.Mock).mockClear();
  mockSessionStorage.clear();
});

afterAll(() => {
  window.addEventListener = originalAddEventListener;
  window.removeEventListener = originalRemoveEventListener;
});

describe('useSaveFormValuesToSessionStorage', () => {
  const mockGetValues = jest.fn(() => ({
    field1: 'value1',
    field2: 'value2',
  })) as unknown as UseFormGetValues<{
    field1: string;
    field2: string;
  }>;

  const storageKey = 'test-form';

  it('сохраняет значения формы в sessionStorage при размонтировании', () => {
    const { unmount } = renderHook(() =>
      useSaveFormValuesToSessionStorage(mockGetValues, storageKey)
    );

    unmount();

    expect(mockGetValues).toHaveBeenCalled();
    expect(sessionStorage.getItem(storageKey)).toBe(
      JSON.stringify({ field1: 'value1', field2: 'value2' })
    );
  });

  it('добавляет и удаляет обработчик события unload', () => {
    const { unmount } = renderHook(() =>
      useSaveFormValuesToSessionStorage(mockGetValues, storageKey)
    );

    expect(window.addEventListener).toHaveBeenCalledWith('unload', expect.any(Function));

    unmount();

    expect(window.removeEventListener).toHaveBeenCalledWith('unload', expect.any(Function));
  });

  it('сохраняет значения при событии unload', () => {
    renderHook(() => useSaveFormValuesToSessionStorage(mockGetValues, storageKey));

    // Получаем переданный обработчик события
    const unloadHandler = (window.addEventListener as jest.Mock).mock.calls.find(
      (call) => call[0] === 'unload'
    )?.[1];

    // Вызываем обработчик
    unloadHandler?.();

    expect(mockGetValues).toHaveBeenCalled();
    expect(sessionStorage.getItem(storageKey)).toBe(
      JSON.stringify({ field1: 'value1', field2: 'value2' })
    );
  });

  it('обновляет обработчики при изменении storageKey', () => {
    const { rerender } = renderHook(
      ({ key }) => useSaveFormValuesToSessionStorage(mockGetValues, key),
      { initialProps: { key: 'key1' } }
    );

    rerender({ key: 'key2' });

    expect(window.removeEventListener).toHaveBeenCalledWith('unload', expect.any(Function));
    expect(window.addEventListener).toHaveBeenCalledTimes(2);
  });

  it('обновляет обработчики при изменении getValues', () => {
    const newGetValues = jest.fn(() => ({ field3: 'value3' })) as unknown as UseFormGetValues<{
      field3: string;
    }>;

    const { rerender } = renderHook(
      ({ getValues }) => useSaveFormValuesToSessionStorage(getValues, storageKey),
      { initialProps: { getValues: mockGetValues } }
    );

    rerender({ getValues: newGetValues });

    expect(window.removeEventListener).toHaveBeenCalledWith('unload', expect.any(Function));
    expect(window.addEventListener).toHaveBeenCalledTimes(2);
  });
});
