import { render, screen } from '@testing-library/react';
import CompanyForm from './CompanyForm';
import type { CompanyFormEntity } from 'validation/types/schemas';

const data: CompanyFormEntity = {
  fullName: 'ООО АСТОН ДЕВЕЛОПЕРС',
  shortName: 'АСТОН',
  INN: '12312312311',
  OGRN: '1231231230',
  KPP: '123123123',
  bank: 'Сбер',
  accountNumber: '9999999999999999',
  country: 'Россия',
  region: 'Ростовская область',
  district: '',
  city: 'Таганрог',
  street: 'Энгельса',
  house: '31',
  entrance: '1',
  office: '1',
};

describe('LegalPersonalForm', () => {
  test('Форма должна отображаться', () => {
    render(<CompanyForm onClose={jest.fn()} />);
    expect(screen.getByText('Данные компании'));
    expect(screen.getByLabelText('Полное наименование*'));
    expect(screen.getByLabelText('Сокращенное наименование'));
    expect(screen.getByLabelText('ИНН*'));
    expect(screen.getByLabelText('ОГРН'));
    expect(screen.getByLabelText('КПП*'));
    expect(screen.getByLabelText('Банк'));
    expect(screen.getByLabelText('Номер счета'));
    expect(screen.getByLabelText('Страна*'));
    expect(screen.getByLabelText('Область'));
    expect(screen.getByLabelText('Район'));
    expect(screen.getByLabelText('Город'));
    expect(screen.getByLabelText('Улица'));
    expect(screen.getByLabelText('Дом'));
    expect(screen.getByLabelText('Корпус'));
    expect(screen.getByLabelText('Офис'));
  });

  test('Форма пустая и открыта для заполнения при отсутствии data', () => {
    render(<CompanyForm onClose={jest.fn()} />);

    const fullName = screen.getByLabelText('Полное наименование*');
    expect(fullName).not.toBeDisabled();

    const shortName = screen.getByLabelText('Сокращенное наименование');
    expect(shortName).not.toBeDisabled();

    const inn = screen.getByLabelText('ИНН*');
    expect(inn).not.toBeDisabled();

    const ogrn = screen.getByLabelText('ОГРН');
    expect(ogrn).not.toBeDisabled();

    const kpp = screen.getByLabelText('КПП*');
    expect(kpp).not.toBeDisabled();

    const bank = screen.getByLabelText('Банк');
    expect(bank).not.toBeDisabled();

    const number = screen.getByLabelText('Номер счета');
    expect(number).not.toBeDisabled();

    const country = screen.getByLabelText('Страна*');
    expect(country).not.toBeDisabled();

    const region = screen.getByLabelText('Область');
    expect(region).not.toBeDisabled();

    const district = screen.getByLabelText('Район');
    expect(district).not.toBeDisabled();

    const city = screen.getByLabelText('Город');
    expect(city).not.toBeDisabled();

    const street = screen.getByLabelText('Улица');
    expect(street).not.toBeDisabled();

    const house = screen.getByLabelText('Дом');
    expect(house).not.toBeDisabled();

    const entrance = screen.getByLabelText('Корпус');
    expect(entrance).not.toBeDisabled();

    const office = screen.getByLabelText('Офис');
    expect(office).not.toBeDisabled();
  });

  test('Форма заполнена и заблокирована для изменения при наличии data', () => {
    render(<CompanyForm onClose={jest.fn()} data={data} />);

    const fullName = screen.getByLabelText('Полное наименование*');
    expect(fullName).toBeDisabled();
    expect(fullName).toHaveDisplayValue(data.fullName);

    const shortName = screen.getByLabelText('Сокращенное наименование');
    expect(shortName).toHaveDisplayValue(data.shortName);
    expect(shortName).toBeDisabled();

    const inn = screen.getByLabelText('ИНН*');
    expect(inn).toHaveDisplayValue(data.INN);
    expect(inn).toBeDisabled();

    const ogrn = screen.getByLabelText('ОГРН');
    expect(ogrn).toHaveDisplayValue(data.OGRN);
    expect(ogrn).toBeDisabled();

    const kpp = screen.getByLabelText('КПП*');
    expect(kpp).toHaveDisplayValue(data.KPP);
    expect(kpp).toBeDisabled();

    const bank = screen.getByLabelText('Банк');
    expect(bank).toHaveDisplayValue(data.bank);
    expect(bank).toBeDisabled();

    const accountNumber = screen.getByLabelText('Номер счета');
    expect(accountNumber).toHaveDisplayValue(data.accountNumber);
    expect(accountNumber).toBeDisabled();

    const country = screen.getByLabelText('Страна*');
    expect(country).toHaveDisplayValue(data.country);
    expect(country).toBeDisabled();

    const region = screen.getByLabelText('Область');
    expect(region).toHaveDisplayValue(data.region);
    expect(region).toBeDisabled();

    const district = screen.getByLabelText('Район');
    expect(district).toHaveDisplayValue(data.district);
    expect(district).toBeDisabled();

    const city = screen.getByLabelText('Город');
    expect(city).toHaveDisplayValue(data.city);
    expect(city).toBeDisabled();

    const street = screen.getByLabelText('Улица');
    expect(street).toHaveDisplayValue(data.street);
    expect(street).toBeDisabled();

    const house = screen.getByLabelText('Дом');
    expect(house).toHaveDisplayValue(data.house);
    expect(house).toBeDisabled();

    const entrance = screen.getByLabelText('Корпус');
    expect(entrance).toHaveDisplayValue(data.entrance);
    expect(entrance).toBeDisabled();

    const office = screen.getByLabelText('Офис');
    expect(office).toHaveDisplayValue(data.office);
    expect(office).toBeDisabled();
  });
});
