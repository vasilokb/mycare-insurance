import { ChangeEvent, FC, memo, useRef } from 'react';
import { Typography, Button, Box } from '@mui/material';
import { useFormContext } from 'react-hook-form';

const ApplicationBlock: FC = () => {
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
        <Box
          component='input'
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
        <Typography mb={1}>
          <Button variant='contained' onClick={() => fileInput.current.click()}>
            Выбрать файл
          </Button>
        </Typography>
        {form.watch('applicationDocument') &&
          [...form.getValues('applicationDocument')].map((el) => (
            <Typography key={el.name} variant='body2' mb={1} component='p'>
              {el.name}
            </Typography>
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

export default memo(ApplicationBlock);
