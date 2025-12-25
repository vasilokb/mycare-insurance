import Box from '@mui/material/Box';
import { FC, useCallback, useState } from 'react';

import { Button, Dialog, DialogContent, DialogContentText, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { FormFileBlock } from 'shared/ui/FormFields/FormFileBlock';

import {
  CommonDatePicker,
  CommonNumberField,
  CommonSelectField,
  CommonTextField,
} from 'shared/ui/FormFields/FormFields';
import InputWrapper from 'shared/ui/InputWrapper';
import { createAutoPayment, createRequestBody } from './api/createAutoPayment';
import styles from './AutoPaymentForm.module.scss';
import { DOCUMENT_TYPE } from './const';
import { IFormAutoValues } from './types/types';

const AutoPaymentForm: FC = () => {
  const {
    control,
    getValues,
    // formState: { isValid },
  } = useFormContext();
  const [open, setOpen] = useState<boolean>(false);
  const [isError, setIsError] = useState<boolean>(false);

  const handleClose = () => {
    setOpen(false);
  };

  const handleSubmit = useCallback(async () => {
    try {
      const values = getValues() as IFormAutoValues;
      const requestBody = createRequestBody(values);
      await createAutoPayment(requestBody);
      setOpen(true);
      setIsError(false);
    } catch (error) {
      setOpen(true);
      setIsError(true);
    }
  }, [getValues]);

  return (
    <div className={styles.formBlock}>
      <Box sx={{ width: '100%' }}>
        <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2, width: '400px' }}>
          <InputWrapper
            LeftInput={
              <CommonNumberField
                width={250}
                control={control}
                name='claimAmount'
                rules={{ required: true }}
                label='Необходимая сумма выплаты, руб.'
              />
            }
          />
          <InputWrapper
            LeftInput={
              <CommonTextField
                width={640}
                height={100}
                control={control}
                name='descriptionOfDamage'
                rules={{ required: true }}
                label='Описание повреждений'
              />
            }
          />
          <InputWrapper
            LeftInput={
              <CommonDatePicker
                width={250}
                control={control}
                label='Дата инцидента'
                name='dateOfAccident'
                rules={{ required: true }}
              />
            }
          />
          <Typography color='text.secondary' mb={2} component='legend' variant='h6'>
            Подтверждающие документы
          </Typography>
          <InputWrapper
            LeftInput={
              <CommonSelectField
                width={250}
                control={control}
                name='documentType'
                rules={{ required: true }}
                options={DOCUMENT_TYPE}
                label='Тип документа'
              />
            }
          />
          <FormFileBlock width={250} />
          <Button
            onClick={handleSubmit}
            type='submit'
            style={{ width: '130px' }}
            variant='contained'
            // disabled={!isValid}
          >
            Отправить
          </Button>
        </Box>
      </Box>
      <Dialog open={open} onClose={handleClose}>
        <DialogContent>
          <DialogContentText>
            {isError ? 'Что-то пошло не так, попробуйте позже' : 'Успешно отправлено'}
          </DialogContentText>
        </DialogContent>
      </Dialog>
    </div>
  );
};

export default AutoPaymentForm;
