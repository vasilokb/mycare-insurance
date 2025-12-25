import ClearIcon from '@mui/icons-material/Clear';
import { Box, Button, Typography } from '@mui/material';
import { ChangeEvent, FC, useRef } from 'react';
import { useFormContext } from 'react-hook-form';

interface ApplicationBlockProps {
  width?: string | number;
}

export const FormFileBlock: FC<ApplicationBlockProps> = ({ width = '100%' }) => {
  const form = useFormContext();
  const fileInput = useRef<HTMLInputElement | null>(null);

  const onChange = (e: ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files.length > 0) {
      const filesArray = Array.from(e.target.files);
      form.setValue('applicationDocument', filesArray, { shouldValidate: true });

      if (filesArray.length > 0) {
        form.setValue('documentName', filesArray[0].name, { shouldValidate: true });
      }
    }
  };

  const onRemoveFile = (fileName: string) => {
    const currentFiles = form.getValues('applicationDocument') || [];
    const filteredFiles = currentFiles.filter((file: File) => file.name !== fileName);

    form.setValue('applicationDocument', filteredFiles.length > 0 ? filteredFiles : null, {
      shouldValidate: true,
    });

    if (filteredFiles.length === 0) {
      form.setValue('documentName', '', { shouldValidate: true });
    }

    if (fileInput.current) {
      fileInput.current.value = '';
    }
  };

  return (
    <Box mb={3} sx={{ width }}>
      <input
        type='file'
        accept='image/*'
        name='applicationDocument'
        ref={(e) => {
          form.register('applicationDocument');
          fileInput.current = e;
        }}
        onChange={onChange}
        multiple
        style={{ display: 'none' }}
      />
      <Box mb={1} sx={{ width: '100%' }}>
        <Button
          variant='contained'
          fullWidth
          onClick={() => fileInput.current?.click()}
          sx={{
            backgroundColor: '#fff',
            color: 'black',
            width: '100%',
            border: '1px solid #acaaaa',
            boxShadow: '0px 4px 10px rgba(0, 0, 0, 0.3)',
            borderRadius: '8px',
            '&:hover': {
              backgroundColor: '#f5f5f5',
              boxShadow: '0px 6px 14px rgba(0, 0, 0, 0.5)',
            },
          }}
        >
          Выбрать файл <br /> JPEG, PDF, DOC
        </Button>
      </Box>
      {form.watch('applicationDocument') &&
        Array.from(form.getValues('applicationDocument')).map((el: File) => (
          <Box
            component='p'
            key={el.name}
            sx={{
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'space-between',
            }}
          >
            <Typography variant='body2'>{el.name}</Typography>
            <ClearIcon sx={{ cursor: 'pointer' }} onClick={() => onRemoveFile(el.name)} />
          </Box>
        ))}
      <Typography color='error.main' mb={1} variant='body2'>
        {form.watch('applicationDocument')
          ? null
          : form.getFieldState('applicationDocument').error?.message}
      </Typography>
    </Box>
  );
};
