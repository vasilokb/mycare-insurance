import { Box, Button } from '@mui/material';
import { AddDraftsNew } from 'pages/News/MockNews';
import React from 'react';
import { useFormContext } from 'react-hook-form';
import { CommonDatePicker, CommonTextField } from 'shared/ui/FormFields/FormFields';

interface Props {
  setTogle: React.Dispatch<React.SetStateAction<boolean>>;
}

export const AddDrafts = ({ ...props }: Props) => {
  const { trigger, reset, control, watch } = useFormContext();

  const onSubmit = async () => {
    const isValidated = await trigger(['text', 'title', 'publication_datetime']);
    const [title, text, publication_datetime] = watch(['title', 'text', 'publication_datetime']);
    if (isValidated) {
      AddDraftsNew(title, text, publication_datetime);
      props.setTogle(true);
      reset();
    }
  };
  return (
    <div>
      <Box component="h2">Новый черновик</Box>
      <Box
        component="form"
        sx={{
          display: 'flex',
          flexDirection: 'column',
        }}
      >
        <Box sx={{ width: '200px', margin: '15px' }}>
          <CommonTextField control={control} name="title" label="Название новости" />
        </Box>
        <Box sx={{ margin: '15px' }}>
          <CommonTextField
            control={control}
            name="text"
            label="Название новости"
            multiline={true}
            rows={10}
          />
        </Box>
        <Box sx={{ width: '200px', margin: '15px' }}>
          <CommonDatePicker name="publication_datetime" control={control} />
        </Box>
        <Button type="button" onClick={onSubmit}>
          Создать
        </Button>
        <Button
          onClick={() => {
            props.setTogle(true);
          }}
        >
          Отмена
        </Button>
      </Box>
    </div>
  );
};
