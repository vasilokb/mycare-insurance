import { Typography, Button, Box } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { ChangeEvent, useRef } from 'react';
import ClearIcon from '@mui/icons-material/Clear';

export const ApplicationBlock = () => {
  const form = useFormContext();
  const fileInput = useRef(null);

  const onChange = (e: ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files.length > 0) {
      form.setValue('applicationDocument', e.target.files);
    }
  };

  return (
    <fieldset>
      <Typography mb={3}>
        <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
          Вложение:
        </Typography>
        <input
          type='file'
          accept='image/*'
          name='applicationDocument'
          ref={(e) => {
            form.register('applicationDocument');
            fileInput.current = e;
          }}
          onChange={onChange}
          multiple={true}
          style={{ display: 'none' }}
        />
        <Typography mb={1}>
          <Button variant='contained' onClick={() => fileInput.current.click()}>
            Выбрать файл
          </Button>
        </Typography>
        {form.watch('applicationDocument') &&
          [...form.getValues('applicationDocument')].map((el) => (
            <Box component='p' mr={1} key={el.name} sx={{ display: 'flex' }}>
              <Typography key={el.name} variant='body2' mb={1} component='p'>
                {el.name}
              </Typography>
              <ClearIcon />
            </Box>
          ))}
        <Typography color='error.main' mb={1} variant='body2' component='p'>
          {form.watch('applicationDocument')
            ? null
            : form.getFieldState('applicationDocument').error?.message}
        </Typography>
      </Typography>
    </fieldset>
  );
};
