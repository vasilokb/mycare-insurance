import type { LegalPersonalFormEntity } from 'validation/types/schemas';
import LegalPersonalForm from './index';
import { render, screen } from '@testing-library/react';

const onClose = jest.fn();
const defaultValues: LegalPersonalFormEntity = {
  lastName: 'Иванов',
  firstName: 'Иван',
  middleName: 'Иванович',
  gender: 'male',
  birthDate: '12.07.2000',
  role: 'Менеджер',
};

describe('LegalPersonalForm', () => {
  test('Форма должна отображаться с корректным заголовком', () => {
    render(<LegalPersonalForm onClose={onClose} />);
    expect(screen.getByText('Личные данные'));
    screen.getByLabelText('Фамилия*');
    screen.getByLabelText('Имя*');
    screen.getByLabelText('Отчество');
    screen.getByLabelText('Дата рождения');
    screen.getByLabelText('Должность*');
    screen.getByLabelText('Пол*');
  });

  test('Форма пустая и открыта для заполнения при отсутствии data', () => {
    render(<LegalPersonalForm onClose={onClose} />);

    const lastName = screen.getByLabelText('Фамилия*');
    expect(lastName).not.toBeDisabled();

    const firstName = screen.getByLabelText('Имя*');
    expect(firstName).not.toBeDisabled();

    const middleName = screen.getByLabelText('Отчество');
    expect(middleName).not.toBeDisabled();

    const gender = screen.getByLabelText('Пол*');
    expect(gender).not.toBeDisabled();

    const birthDate = screen.getByLabelText('Дата рождения');
    expect(birthDate).not.toBeDisabled();

    const role = screen.getByLabelText('Должность*');
    expect(role).not.toBeDisabled();
  });

  test('Форма заполнена и заблокирована для изменения при наличии data', () => {
    render(<LegalPersonalForm onClose={onClose} data={defaultValues} />);

    const lastName = screen.getByLabelText('Фамилия*');
    expect(lastName).toHaveDisplayValue(defaultValues.lastName);
    expect(lastName).toBeDisabled();

    const firstName = screen.getByLabelText('Имя*');
    expect(firstName).toHaveDisplayValue(defaultValues.firstName);
    expect(firstName).toBeDisabled();

    const middleName = screen.getByLabelText('Отчество');
    expect(middleName).toHaveDisplayValue(defaultValues.middleName);
    expect(middleName).toBeDisabled();

    const gender = screen.getByLabelText('Пол*');
    expect(gender).toHaveDisplayValue(defaultValues.gender);
    expect(gender).toBeDisabled();

    const birthDate = screen.getByLabelText('Дата рождения');
    expect(birthDate).toHaveDisplayValue(defaultValues.birthDate);
    expect(birthDate).toBeDisabled();

    const role = screen.getByLabelText('Должность*');
    expect(role).toHaveDisplayValue(defaultValues.role);
    expect(role).toBeDisabled();
  });
});
