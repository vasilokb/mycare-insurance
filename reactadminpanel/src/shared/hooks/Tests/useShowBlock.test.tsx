import { renderHook } from '@testing-library/react';
import { useShowBlock } from '../useShowBlock';
import { formWrapperCreator } from 'shared/utils/ForTesting/formWrapperCreator';

describe('Тесты хука useShowBlock', () => {
  it('Вызывает сетер при наличии значение во всех отслеживаемых полях', () => {
    const watchedValues = ['testName', 'testSurname', 'testEmail'];

    const setShowBlock = jest.fn(() => null) as unknown as React.Dispatch<
      React.SetStateAction<boolean>
    >;

    renderHook(() => useShowBlock(setShowBlock, watchedValues), {
      wrapper: formWrapperCreator(),
    });

    expect(setShowBlock).toHaveBeenCalled();
  });

  it('Не вызывает сетер при отсутствии  одного значения из отслеживаемых полей', () => {
    const watchedValues = ['testName', 'testSurname', 'testEmail'];

    const setShowBlock = jest.fn(() => null) as unknown as React.Dispatch<
      React.SetStateAction<boolean>
    >;

    const defaultValues = {
      testName: 'string',
      testSurname: 'string',
    };

    renderHook(() => useShowBlock(setShowBlock, watchedValues), {
      wrapper: formWrapperCreator(defaultValues),
    });

    expect(setShowBlock).not.toHaveBeenCalled();
  });
});
