import { FieldName } from 'entities/user/types';
import { TUserDocumentForm, TUserContactsForm, TUserInfoForm } from 'entities/user/types';
import { UserContactsSchema } from 'entities/user';
import { defaultErrorMessages } from '../const';

export const createHandleNameInputChange =
  (
    setError: (name: keyof TUserInfoForm, error: { type: string; message: string }) => void,
    setValue: (name: keyof TUserInfoForm, value: string) => void,
    errorMessages = defaultErrorMessages
  ) =>
  (fieldName: keyof TUserInfoForm) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    const filteredValue = value.replace(/[^а-яА-ЯёЁ\s-]/g, '').replace(/\s{2,}/g, ' ');
    setValue(fieldName, filteredValue);
    if (value !== filteredValue) {
      setError(fieldName, {
        type: 'manual',
        message: errorMessages[fieldName] || 'Некорректное значение',
      });
    } else {
      setError(fieldName, { type: 'manual', message: '' });
    }
    if (filteredValue.endsWith('-')) {
      setError(fieldName, { type: 'manual', message: '' });
    }
  };

export const createHandleEmailInputChange =
  (
    setError: (name: keyof TUserContactsForm, error: { type: string; message: string }) => void,
    setValue: (name: keyof TUserContactsForm, value: string) => void
  ) =>
  (fieldName: keyof TUserContactsForm, errorMessage: string) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    const filteredValue = value.replace(/[^a-zA-Z0-9._@-]/g, '');
    const atSymbolCount = filteredValue.split('@').length - 1;
    if (atSymbolCount > 1) {
      return;
    }
    setValue(fieldName, filteredValue);
    if (value !== filteredValue) {
      setError(fieldName, { type: 'manual', message: errorMessage });
    } else {
      const isValidEmail = UserContactsSchema.shape.email.safeParse(filteredValue);
      if (!isValidEmail.success) {
        setError(fieldName, { type: 'manual', message: isValidEmail.error.errors[0].message });
      } else {
        setError(fieldName, { type: 'manual', message: '' });
      }
    }
  };

export const createHandlePhoneInputChange =
  (
    setError: (name: keyof TUserContactsForm, error: { type: string; message: string }) => void,
    setValue: (name: keyof TUserContactsForm, value: string) => void
  ) =>
  (fieldName: keyof TUserContactsForm, errorMessage: string) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const inputValue = event.target.value;
    if (!/^[0-9\s\+\(\)\-]*$/.test(inputValue)) {
      setError(fieldName, { type: 'manual', message: errorMessage });
      return;
    }
    const value = inputValue.replace(/\D/g, '');
    let formattedValue = '+7 ';
    if (value.length >= 2) {
      formattedValue += `(${value.slice(1, 4)}) `;
    }
    if (value.length >= 5) {
      formattedValue += `${value.slice(4, 7)}-`;
    }
    if (value.length >= 8) {
      formattedValue += `${value.slice(7, 9)}-`;
    }
    if (value.length >= 10) {
      formattedValue += value.slice(9, 11);
    }
    setValue(fieldName, formattedValue);
    if (value.length < 10) {
      setError(fieldName, { type: 'manual', message: errorMessage });
    } else {
      setError(fieldName, { type: 'manual', message: '' });
    }
  };

export const createHandleInputPassportChange =
  (
    setError: (name: keyof TUserDocumentForm, error: { type: string; message: string }) => void,
    setValue: (name: keyof TUserDocumentForm, value: string) => void
  ) =>
  (fieldName: keyof TUserDocumentForm, errorMessage: string) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    let filteredValue: string;
    if (fieldName === 'documentSeries') {
      filteredValue = value.replace(/[^0-9]/g, '');
      if (filteredValue.length > 4) {
        setError(fieldName, { type: 'manual', message: errorMessage });
        return;
      }
    } else if (fieldName === 'documentNumber') {
      filteredValue = value.replace(/[^0-9]/g, '');
      if (filteredValue.length > 6) {
        setError(fieldName, { type: 'manual', message: errorMessage });
        return;
      }
    } else if (fieldName === 'issuedBy') {
      filteredValue = value.replace(/[^а-яА-ЯёЁ0-9\s]/g, '');
      if (filteredValue.length > 100) {
        setError(fieldName, { type: 'manual', message: errorMessage });
        return;
      }
    } else {
      filteredValue = value;
    }
    if (value !== filteredValue) {
      setError(fieldName, { type: 'manual', message: errorMessage });
    } else {
      setError(fieldName, { type: 'manual', message: '' });
    }
    setValue(fieldName, filteredValue);
  };

export const createHandleInputChange =
  (
    setError: (name: FieldName, error: { type: string; message: string }) => void,
    setValue: (name: FieldName, value: string) => void
  ) =>
  (fieldName: FieldName, errorMessage: string) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;

    const regex = fieldName.endsWith('street') ? /[^а-яА-ЯёЁ0-9\s-]/g : /[^а-яА-ЯёЁ\s-]/g;

    const filteredValue = value
      .replace(regex, '')
      .replace(/\s{2,}/g, ' ')
      .replace(/--+/g, '-')
      .replace(/- /g, '-')
      .replace(/ -/g, '-')
      .replace(/^[a-zа-яё]/, (match) => match.toUpperCase());

    if (value !== filteredValue) {
      setError(fieldName, {
        type: 'manual',
        message: errorMessage,
      });
    } else {
      setError(fieldName, { type: 'manual', message: '' });
    }
    if (filteredValue.length <= 50) {
      setValue(fieldName, filteredValue);
    } else {
      setError(fieldName, { type: 'manual', message: errorMessage });
    }
  };

export const createHandleNumberInputChange =
  (
    setError: (name: FieldName, error: { type: string; message: string }) => void,
    setValue: (name: FieldName, value: string) => void
  ) =>
  (fieldName: FieldName, errorMessage: string) =>
  (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;

    let filteredValue;
    if (fieldName.includes('porch') || fieldName.includes('apartment')) {
      filteredValue = value.replace(/[^0-9]/g, '');
    } else if (fieldName.includes('house')) {
      filteredValue = value.replace(/[^0-9а-яА-Я]/g, '');
    } else {
      filteredValue = value;
    }

    if (value !== filteredValue) {
      setError(fieldName, { type: 'manual', message: errorMessage });
    } else {
      setError(fieldName, { type: 'manual', message: '' });
    }
    if (filteredValue.length <= 10) {
      setValue(fieldName, filteredValue);
    } else {
      setError(fieldName, { type: 'manual', message: errorMessage });
    }
  };
