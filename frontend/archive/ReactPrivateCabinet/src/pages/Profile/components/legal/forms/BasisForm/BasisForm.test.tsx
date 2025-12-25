import { render, screen } from '@testing-library/react';
import BasisForm from './BasisForm';
import type { BasisFormEntity } from 'validation/types/schemas';

const data: BasisFormEntity = {
  basisType: 'proxy',
  basisNumber: '123123123',
  basisStartDate: '12.07.2020',
  basisEndDate: '12.07.2025',
};

describe('LegalPersonalForm', () => {
  test('Форма должна отображаться', () => {
    render(<BasisForm onClose={jest.fn()} />);
    expect(screen.getByText('Документ - основание'));
    expect(screen.getByLabelText('Тип документа*'));
    expect(screen.getByLabelText('Номер документа'));
    expect(screen.getByLabelText('Начало действия'));
    expect(screen.getByLabelText('Окончание действия'));
  });

  test('Форма пустая и открыта для заполнения при отсутствии data', () => {
    render(<BasisForm onClose={jest.fn()} />);

    const basisType = screen.getByLabelText('Тип документа*');
    expect(basisType).not.toBeDisabled();

    const basisNumber = screen.getByLabelText('Номер документа');
    expect(basisNumber).not.toBeDisabled();

    const basisStartDate = screen.getByLabelText('Начало действия');
    expect(basisStartDate).not.toBeDisabled();

    const basisEndDate = screen.getByLabelText('Окончание действия');
    expect(basisEndDate).not.toBeDisabled();
  });

  test('Форма заполнена и заблокирована для изменения при наличии data', () => {
    render(<BasisForm onClose={jest.fn()} />);

    const basisType = screen.getByLabelText('Тип документа*');
    expect(basisType).toBeDisabled();
    expect(basisType).toHaveValue(data.basisType);

    const basisNumber = screen.getByLabelText('Номер документа');
    expect(basisNumber).toBeDisabled();
    expect(basisNumber).toHaveDisplayValue(data.basisNumber);

    const basisStartDate = screen.getByLabelText('Начало действия');
    expect(basisStartDate).toBeDisabled();
    expect(basisStartDate).toHaveValue(data.basisStartDate);

    const basisEndDate = screen.getByLabelText('Окончание действия');
    expect(basisEndDate).toBeDisabled();
    expect(basisEndDate).toHaveValue(data.basisEndDate);
  });
});
