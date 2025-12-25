import { renderHook } from '@testing-library/react';
import { useSaveFormValuesToSessionStorage } from '../useSaveFormValuesToSessionStorage';
import { FieldValues, UseFormGetValues } from 'react-hook-form';

describe('Tests useSaveFormValuesToSessionStorage', () => {
  const sessionStorageKey = 'test';

  afterEach(() => {
    sessionStorage.setItem(sessionStorageKey, '');
  });

  it('Должен сохранять значения в session storage при unmount', () => {
    const testData = {
      testIsWork: true,
      testDateOfBirth: '2024-05-01T21:00:00.000Z',
      testCity: 'Нижний Новгород',
      testNumber: 12,
    };

    const getValues = jest.fn(() => {
      return testData;
    }) as unknown as UseFormGetValues<FieldValues>;

    const { unmount } = renderHook(() =>
      useSaveFormValuesToSessionStorage(getValues, sessionStorageKey)
    );

    unmount();

    const savedData = JSON.parse(sessionStorage.getItem(sessionStorageKey));

    expect(savedData).toEqual(testData);
  });
});
