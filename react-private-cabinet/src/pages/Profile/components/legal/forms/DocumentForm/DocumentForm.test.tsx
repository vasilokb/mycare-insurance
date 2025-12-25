import { render, screen } from '@testing-library/react';
import DocumentForm from './DocumentForm';
import type { DocumentFormEntity } from 'validation/types/schemas';

const data: DocumentFormEntity = {
  documentSeries: '1234',
  documentNumber: '123123',
  issuedDate: '12.07.2014',
  expirationDate: '12.07.2045',
  issuedBy: 'УФМС по области',
};

describe('DocumentForm', () => {
  test('Форма должна отображаться', () => {
    render(<DocumentForm onClose={jest.fn()} />);

    expect(screen.getByText('Паспортные данные'));
    expect(screen.getByLabelText('Серия*'));
    expect(screen.getByLabelText('Номер*'));
    expect(screen.getByLabelText('Дата выдачи'));
    expect(screen.getByLabelText('Срок действия'));
    expect(screen.getByLabelText('Кем выдан*'));
  });

  test('Форма пустая и открыта для заполнения при отсутствии data', () => {
    render(<DocumentForm onClose={jest.fn()} />);

    const series = screen.getByLabelText('Серия*');
    expect(series).not.toBeDisabled();

    const number = screen.getByLabelText('Номер*');
    expect(number).not.toBeDisabled();

    const issuedDate = screen.getByLabelText('Дата выдачи');
    expect(issuedDate).not.toBeDisabled();

    const issuedBy = screen.getByLabelText('Кем выдан*');
    expect(issuedBy).not.toBeDisabled();
  });

  test('Форма заполнена и заблокирована для изменения при наличии data', () => {
    render(<DocumentForm onClose={jest.fn()} data={data} />);

    const series = screen.getByLabelText('Серия*');
    expect(series);
    expect(series).toHaveDisplayValue(data.documentSeries);
    expect(series).toBeDisabled();

    const number = screen.getByLabelText('Номер*');
    expect(number);
    expect(number).toHaveDisplayValue(data.documentNumber);
    expect(number).toBeDisabled();

    const issuedDate = screen.getByLabelText('Дата выдачи');
    expect(issuedDate);
    expect(issuedDate).toHaveDisplayValue(data.issuedDate);
    expect(issuedDate).toBeDisabled();

    const expirationDate = screen.getByLabelText('Срок действия');
    expect(expirationDate);
    expect(expirationDate).toHaveDisplayValue(data.expirationDate);
    expect(expirationDate).toBeDisabled();

    const issuedBy = screen.getByLabelText('Кем выдан*');
    expect(issuedBy);
    expect(issuedBy).toHaveDisplayValue(data.issuedBy);
    expect(issuedBy).toBeDisabled();
  });
});
