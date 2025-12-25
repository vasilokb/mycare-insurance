import { Box } from '@mui/material';
import { useMemo, useState, type SyntheticEvent, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import type { DocumentFormEntity } from 'validation/types/schemas';
import { zodResolver } from '@hookform/resolvers/zod';
import { DocumentSchema } from 'validation/commonFormSchemas';
import { CommonTextField, CommonDatePicker } from '../../../UI';
import { FormFooter } from '../components/FormFooter';
import { FormWrapper } from '../components/FormWrapper';
import { FormHeader } from '../components/FormHeader';
import { getExpirationDate } from 'utils/dateUtils';
import s from '../styles/form.module.css';

interface Props {
  data?: DocumentFormEntity;
  onClose: (e: SyntheticEvent) => void;
}
export const DocumentForm = ({ data, onClose }: Props) => {
  const { handleSubmit, control, watch, getValues, reset } = useForm<DocumentFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(DocumentSchema),
  });
  const [disabled, setDisabled] = useState(!!data);

  const [documentSeries, setDocumentSeries] = useState(data?.documentSeries);
  const [documentNumber, setDocumentNumber] = useState(data?.documentNumber);
  const [issuedDate, setIssuedDate] = useState(data?.issuedDate);
  const [expiratDate, setExpirationDate] = useState(data?.expirationDate);
  const [issuedBy, setIssuedBy] = useState(data?.issuedBy);

  useEffect(() => {}, [documentSeries, documentNumber, issuedDate, expiratDate, issuedBy]);

  const submitForm = (data: Props['data']) => {
    fetch('https://jsonplaceholder.typicode.com/posts', {
      method: 'POST',
      headers: {
        'Content-type': 'application/json',
      },
      body: JSON.stringify(data),
    });
  };
  const watchIssuedDate = watch('issuedDate');

  const expirationDate = useMemo<string>(() => {
    const value = getExpirationDate(watchIssuedDate);
    if (!value || Number.isNaN(value.getTime())) {
      return '';
    }
    return value.toLocaleDateString();
  }, [watchIssuedDate]);

  const handleSave = () => {
    setDocumentSeries(getValues('documentSeries'));
    setDocumentNumber(getValues('documentNumber'));
    setIssuedDate(getValues('issuedDate'));
    setExpirationDate(getValues('expirationDate'));
    setIssuedBy(getValues('issuedBy'));

    setDisabled(true);
  };

  const handleClose = (event) => {
    if (documentSeries || documentNumber || issuedDate || expiratDate || issuedBy) {
      setDisabled(true);
      reset({
        documentSeries: documentSeries || '',
        documentNumber: documentNumber || '',
        issuedDate: issuedDate || '',
        issuedBy: issuedBy || '',
      });
    } else {
      onClose(event);
    }
  };

  const handleFalseDisabled = () => {
    setDisabled(false);
  };

  return (
    <FormWrapper>
      <FormHeader>Паспортные данные</FormHeader>
      <Box
        component="form"
        onSubmit={handleSubmit(submitForm)}
        sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}
      >
        <Box className={s.half}>
          <CommonTextField control={control} name="documentSeries" disabled={disabled} />
          <CommonTextField control={control} name="documentNumber" disabled={disabled} />
        </Box>
        <Box className={s.half}>
          <CommonDatePicker control={control} name="issuedDate" disabled={disabled} />
          <CommonDatePicker
            control={control}
            name="expirationDate"
            disabled={true}
            {...{
              ...(expirationDate && { value: expirationDate }),
            }}
          />
        </Box>
        <CommonTextField control={control} name="issuedBy" disabled={disabled} />
        <FormFooter
          onCancel={handleClose}
          isFilled={disabled}
          enableForm={handleFalseDisabled}
          onSave={handleSave}
        />
      </Box>
    </FormWrapper>
  );
};

export default DocumentForm;
