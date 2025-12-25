import { Box, Button, CircularProgress, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import styles from '../stepStyles.module.scss';
import { Input, PasswordField } from '@packages/shared/src/components';
import { useState } from 'react';
import { ModalMessage } from '../ModalMessage';
import { IEmployee, useAddEmployeeMutation } from 'entities/user';

export const FIELD_TO_VALIDATE: string[] = [
  'lastName',
  'firstName',
  'middleName',
  'dateOfBirth',
  'phone',
  'email',
  'password',
  'repeatPassword',
];
export interface IProps {
  moveBackward?: () => void;
  method?: string;
}

export interface IError {
  data: string;
  error: string;
  originalStatus: string;
  status: string;
}

export const StepTwoEmployee = ({ moveBackward, method }: IProps) => {
  const { control, trigger, getValues } = useFormContext();
  const [error, setError] = useState<IError>();
  const [addEmployee, { isLoading: isAddingEmployee }] = useAddEmployeeMutation();

  const modalError = ModalMessage({
    text: `Ошибка: ${error?.status || 'Неизвестно'} Код ошибки: ${error?.originalStatus || 'Неизвестно'} `,
    titel: 'Сотрудник с такими данными уже существует',
  });
  const modalSuccess = ModalMessage({
    text: `Сотрудник успешно добавлен в базу данных`,
    titel: 'Сообщение об успешной операции с сотрудником',
  });

  const handleBackward = () => {
    moveBackward();
  };

  const formatDateToBackend = (dateInput: Date | string): string => {
    if (dateInput === undefined || dateInput === null || dateInput === '') {
      return '';
    }
    let dateObj: Date;
    if (dateInput instanceof Date) {
      dateObj = dateInput;
    } else if (typeof dateInput === 'string' || typeof dateInput === 'number') {
      dateObj = new Date(dateInput);
    } else {
      console.error(
        'formatDateToBackend received unexpected type for dateInput:',
        typeof dateInput,
        dateInput
      );
      return '';
    }
    if (isNaN(dateObj.getTime())) {
      console.error('formatDateToBackend: Invalid Date object created from input:', dateInput);
      return '';
    }
    const year = dateObj.getFullYear();
    const month = String(dateObj.getMonth() + 1).padStart(2, '0');
    const day = String(dateObj.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
  };

  const handleNext = async () => {
    const isValidated = await trigger(FIELD_TO_VALIDATE);

    if (isValidated) {
      const currentFormValues = getValues();

      const employeeData: IEmployee = {
        email: currentFormValues.email,
        password: currentFormValues.password,
        phone: currentFormValues.phone,
        userType: 'EMPLOYEE',
        firstName: currentFormValues.firstName,
        lastName: currentFormValues.lastName,
        middleName: currentFormValues.middleName || '',
        birthDate: formatDateToBackend(currentFormValues.dateOfBirth),
        department: currentFormValues.department || 'something',
        position: currentFormValues.position || 'something',
      };

      try {
        if (method === 'POST') {
          await addEmployee({ data: employeeData }).unwrap();
          modalSuccess.handleOpen();
        }
      } catch (err) {
        setError(err as IError);
        modalError.handleOpen();
      }
    }
  };

  return (
    <Box className={styles.stepContainer}>
      <Box sx={{ width: '500px', margin: '0 auto' }}>
        <Typography variant='h6'>Данные для входа</Typography>
        <Box className={styles.fieldContainer}>
          <Input name='email' max={128} control={control} />
        </Box>
        <Box className={styles.fieldContainer}>
          <PasswordField rules={{ maxLength: 50 }} name='password' control={control} />
        </Box>
        <Box className={styles.fieldContainer}>
          <PasswordField
            info={null}
            rules={{ maxLength: 50 }}
            name='repeatPassword'
            control={control}
          />
        </Box>
        <Box className={styles.navigationContainer}>
          <Button type='button' variant='outlined' onClick={handleBackward}>
            Назад
          </Button>
          <Button type='button' variant='outlined' onClick={handleNext}>
            {isAddingEmployee ? <CircularProgress size={24} /> : 'Отправить'}
          </Button>
        </Box>
        {modalError.open && modalError.ModalCustom()}
        {modalSuccess.open && modalSuccess.ModalCustom()}
      </Box>
    </Box>
  );
};
