import ClearIcon from '@mui/icons-material/Clear';
import { Box, Grid, Typography } from '@mui/material';
import { ChangeEvent, FC, memo, useRef } from 'react';
import { useFormContext } from 'react-hook-form';
import Card from '../Card';

export interface IFilePickerProps {
  name: string;
  docName?: string;
  width?: string | number;
  label?: string;
}

const FilePicker: FC<IFilePickerProps> = ({
  name,
  docName = 'documentName',
  label = 'Выбрать файл\n JPEG, PDF, DOC',
  width,
}) => {
  const form = useFormContext();
  const fileInput = useRef<HTMLInputElement | null>(null);

  const onChange = (e: ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files.length > 0) {
      const filesArray = Array.from(e.target.files);
      form.setValue(name, filesArray, { shouldValidate: true });

      if (filesArray.length > 0) {
        form.setValue(docName, filesArray[0].name, { shouldValidate: true });
      }
    }
  };

  const onRemoveFile = (fileName: string) => {
    const currentFiles = form.getValues(name) || [];
    const filteredFiles = currentFiles.filter((file: File) => file.name !== fileName);

    form.setValue(name, filteredFiles.length > 0 ? filteredFiles : null, {
      shouldValidate: true,
    });

    if (filteredFiles.length === 0) {
      form.setValue(docName, '', { shouldValidate: true });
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
        name={name}
        ref={(e) => {
          form.register(name);
          fileInput.current = e;
        }}
        onChange={onChange}
        multiple
        style={{ display: 'none' }}
      />
      <Card mb={1} withScale onClick={() => fileInput.current?.click()}>
        <Typography>{label}</Typography>
      </Card>
      {form.watch(name) &&
        Array.from(form.getValues(name)).map((el: File) => (
          <Grid container alignItems='center' justifyContent='space-between' key={el.name}>
            <Typography>{el.name}</Typography>
            <ClearIcon sx={{ cursor: 'pointer' }} onClick={() => onRemoveFile(el.name)} />
          </Grid>
        ))}
      <Typography color='error.main' mb={1} variant='body2'>
        {form.watch(name) ? null : form.getFieldState(name).error?.message}
      </Typography>
    </Box>
  );
};

export default memo(FilePicker);
