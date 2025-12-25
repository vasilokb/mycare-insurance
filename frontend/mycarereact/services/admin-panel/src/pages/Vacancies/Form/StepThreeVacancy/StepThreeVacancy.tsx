import { Box, Button, CircularProgress, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonSelectField, CommonTextField } from 'shared/ui/FormFields/FormFields';
import { ModalTravel } from 'pages/Offices/components/ModalTravel';
import { useState } from 'react';
import { IError, IVacancyProps } from '../../types/TypesVacancy';
import {
  useAddVacancyMutation,
  useUpdateVacancyMutation,
} from '@packages/shared/src/entities/info/api';
import { IVacancy } from '@packages/shared/src/entities/info/types';
import {
  EMPLOYMENT_TYPE_OPTIONS,
  SCHEDULE_TYPE_OPTIONS,
  VACANCY_STATUS_OPTIONS,
} from '@packages/shared/src/entities/info';
import { formatDateToBackend } from 'shared/utils/Date/formatDateToBack';
import styles from '../stepStyles.module.scss';
import { STEPS } from 'pages/Vacancies/types/const';

const COMMON_ARRAY = [
  'title',
  'descriptionShort',
  'education',
  'experience',
  'skills',
  'employmentType',
  'scheduleType',
  'salary',
];

export const StepThreeVacancies = ({ moveBackward, method }: IVacancyProps) => {
  const { control, trigger, watch, getValues } = useFormContext();
  const [addVacancy, { isLoading: isAddingVacancy }] = useAddVacancyMutation();
  const [updateVacancy, { isLoading: isUpdatingVacancy }] = useUpdateVacancyMutation();
  const [error, setError] = useState<IError>();
  const result = watch();

  const isSubmitting = isAddingVacancy || isUpdatingVacancy;

  const modalError = ModalTravel({
    text: `Ошибка: ${error?.status || 'Неизвестно'} Код ошибки: ${error?.originalStatus || 'Неизвестно'} `,
    titel: 'Ошибка при работе с вакансией',
  });
  const modalSuccess = ModalTravel({
    text: `Вакансия успешно ${method === 'PUT' ? 'обновлена' : 'добавлена'} в базу данных`,
    titel: 'Сообщение об успешной операции с вакансией',
  });

  const handleBackward = () => {
    moveBackward();
  };

  const handleNext = async () => {
    const fieldsToValidate =
      method === 'PUT'
        ? [
            ...COMMON_ARRAY,
            'updateVacancyToOfficeRequestDto.officeName',
            'updateVacancyToContactRequestDto.lastName',
          ]
        : COMMON_ARRAY;

    const isValidated = await trigger(fieldsToValidate);

    if (isValidated) {
      const currentFormValues = getValues();
      const vacancyId = currentFormValues.vacancyId;
      let vacancyData: IVacancy = {
        ...result,
        publicationDate: formatDateToBackend(Date()),
        vacancyId: '038f5891-b80c-41f0-ad12-f2caddc3a98e',
        contact: {
          contactId: 'contactId',
          firstName: 'firstName',
          lastName: 'lastName',
          email: 'qweqwe@mail.ru',
          phoneNumber: 'qweqweqwe',
          telegram: 'telegram',
        },
        contactName: 'contactName',
        contactDto: {
          firstName: 'firstName',
          lastName: 'lastName',
          email: 'mail@mail.ru',
          phoneNumber: '+123123',
          telegram: 'telegram',
        },
        updateVacancyToOfficeRequestDto: {
          officeName: 'officeName',
        },
        updateVacancyToContactRequestDto: {
          lastName: 'lastName',
        },
      };

      if (method === 'PUT') {
        vacancyData = {
          ...vacancyData,
          updateVacancyToOfficeRequestDto: {
            officeName: result.updateVacancyToOfficeRequestDto?.officeName,
          },
          updateVacancyToContactRequestDto: {
            lastName: result.updateVacancyToContactRequestDto?.lastName,
          },
        };
      } else {
        vacancyData = {
          ...vacancyData,
          tasks: 'some tasks',
          offers: 'some offers',
          publicationDate: formatDateToBackend(Date()),
          requirements: 'some requirements',
          officeId: '038f5891-b80c-41f0-ad12-f2caddc3a98e',
          contactDto: {
            firstName: result.contactDto?.firstName,
            lastName: result.contactDto?.lastName,
            email: result.contactDto?.email,
            phoneNumber: result.contactDto?.phoneNumber,
            telegram: result.contactDto?.telegram,
          },
          status: result.status,
        };
      }

      try {
        if (method === 'PUT' && vacancyId) {
          await updateVacancy({ id: vacancyId, data: vacancyData }).unwrap();
        } else {
          await addVacancy({ data: vacancyData, method: method }).unwrap();
        }
        modalSuccess.handleOpen();
      } catch (err) {
        setError(err as IError);
        modalError.handleOpen();
      }
    }
  };

  return (
    <Box className={styles.stepContainer}>
      <Typography variant='h6'>{STEPS[2]}</Typography>
      <Box className={styles.fieldContainer}>
        <CommonSelectField
          control={control}
          rules={{ required: true }}
          name='employmentType'
          options={EMPLOYMENT_TYPE_OPTIONS}
          label='Тип занятости '
        />
      </Box>
      <Box className={styles.fieldContainer}>
        <CommonSelectField
          control={control}
          rules={{ required: true }}
          name='scheduleType'
          options={SCHEDULE_TYPE_OPTIONS}
          label='График работы '
        />
      </Box>
      {method === 'PUT' ? (
        <>
          <Box className={styles.fieldContainer}>
            <CommonTextField
              name='updateVacancyToOfficeRequestDto.officeName'
              control={control}
              rules={{ required: true }}
              label='Место работы '
            />
          </Box>
          <Box className={styles.fieldContainer}>
            <CommonTextField
              name='updateVacancyToContactRequestDto.lastName'
              control={control}
              rules={{ required: true }}
              label='Фамилия контактного лица '
            />
          </Box>
        </>
      ) : (
        <>
          <Box className={styles.fieldContainer}>
            <CommonTextField
              name='officeName'
              control={control}
              rules={{ required: true }}
              label='Место работы '
            />
          </Box>
          <Box className={styles.fieldContainer}>
            <CommonTextField
              name='salary'
              control={control}
              rules={{ required: true, pattern: /^[0-9]+$/ }}
              label='Заработная плата '
              type='number'
            />
          </Box>
          <Box className={styles.fieldContainer}>
            <CommonSelectField
              control={control}
              rules={{ required: true }}
              name='status'
              options={VACANCY_STATUS_OPTIONS}
              label='Статус '
            />
          </Box>
        </>
      )}

      <Box className={styles.navigationContainer}>
        <Button type='button' variant='outlined' onClick={handleBackward}>
          Назад
        </Button>
        <Button type='button' variant='outlined' onClick={handleNext}>
          {isSubmitting ? <CircularProgress size={24} /> : 'Отправить'}
        </Button>
      </Box>
      {modalError.open && modalError.ModalCustom()}
      {modalSuccess.open && modalSuccess.ModalCustom()}
    </Box>
  );
};
