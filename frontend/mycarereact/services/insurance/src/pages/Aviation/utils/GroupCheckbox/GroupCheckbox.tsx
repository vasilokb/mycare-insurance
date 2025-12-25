import { FormControlLabel, Switch, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const GroupCheckbox = () => {
  const {
    setValue,
    getValues,
    formState: { errors },
  } = useFormContext();

  const flightPurpose = getValues('flightPurpose') || [];
  const errorMessage = errors?.flightPurpose?.message as string;

  const handleChange = (value: string) => {
    const newValues = flightPurpose.includes(value)
      ? flightPurpose.filter((v: string) => v !== value)
      : [...flightPurpose, value];
    setValue('flightPurpose', newValues);
  };
  return (
    <>
      <InputWrapper
        LeftInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={() => handleChange('AON')}
                  checked={flightPurpose.includes('AON')}
                />
              }
              label='Авиация общего назначения'
            />
            <Typography color='error.main' variant='body2' component='p'>
              {flightPurpose.length === 0 ? errorMessage : null}
            </Typography>
          </>
        }
        RightInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={() => handleChange('AWORK')}
                  checked={flightPurpose.includes('AWORK')}
                  value='AWORK'
                />
              }
              label='Авиаработы'
            />
            <Typography color='error.main' variant='body2' component='p'>
              {flightPurpose.length === 0 ? errorMessage : null}
            </Typography>
          </>
        }
      />
      <InputWrapper
        LeftInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={() => handleChange('COMMERC')}
                  checked={flightPurpose.includes('COMMERC')}
                  value='COMMERC'
                />
              }
              label='Коммерческие перевозки'
            />
            <Typography color='error.main' variant='body2' component='p'>
              {flightPurpose.length === 0 ? errorMessage : null}
            </Typography>
          </>
        }
        RightInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={() => handleChange('TRAIN')}
                  checked={flightPurpose.includes('TRAIN')}
                  value='TRAIN'
                />
              }
              label='Учебно-тренировочные полеты'
            />
            <Typography color='error.main' variant='body2' component='p'>
              {flightPurpose.length === 0 ? errorMessage : null}
            </Typography>
          </>
        }
      />
    </>
  );
};
