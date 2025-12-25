import { Box, Button } from '@mui/material';
import { SubmitButton } from 'pages/Profile/components/UI';
import s from '../styles/form.module.css';
import type { SyntheticEvent } from 'react';
import { useFormContext } from 'react-hook-form';

interface Props {
  onCancel: (e: SyntheticEvent) => void;
  onSave: (e: SyntheticEvent) => void;
  isFilled: boolean;
  enableForm: () => void;
}
export const FormFooter = ({ onCancel, isFilled, enableForm, onSave }: Props) => {
  const form = useFormContext();
  return (
    <Box component="footer" className={s.half}>
      {!isFilled ? (
        <>
          <Button type="button" onClick={onCancel}>
            Отменить
          </Button>
          <SubmitButton isLoading={false} onClick={onSave} disabled={!form?.formState.isValid}>
            Сохранить
          </SubmitButton>
        </>
      ) : (
        <Button onClick={enableForm}>Изменить</Button>
      )}
    </Box>
  );
};
