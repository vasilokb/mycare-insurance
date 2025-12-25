import { FormControlLabel, Switch, Typography } from '@mui/material';
import { useState } from 'react';
import { useFormContext } from 'react-hook-form';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

export const GroupCheckbox = () => {
  const [chek, setChek] = useState({ a: false, b: false, c: false, d: false });
  const {
    setValue,
    getValues,
    formState: { errors },
  } = useFormContext();

  const str = getValues('flightPurpose') ? true : getValues('flightPurpose');
  const eror = errors?.flightPurpose?.message as string;

  return (
    <>
      <InputWrapper
        LeftInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={(e) => [
                    setValue('flightPurpose', !chek.a ? `${e.target.value}` : ''),
                    setChek({ ...chek, a: !chek.a }),
                  ]}
                  checked={chek.a}
                  value="AON"
                />
              }
              label="Авиация общего назначения"
            />
            <Typography color="error.main" variant="body2" component="p">
              {str ? null : eror}
            </Typography>
          </>
        }
        RightInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={(e) => [
                    setValue('flightPurpose', !chek.b ? `${e.target.value}` : null),
                    setChek({ ...chek, b: !chek.b }),
                  ]}
                  checked={chek.b}
                  value="AWORK"
                />
              }
              label="Авиаработы"
            />
            <Typography color="error.main" variant="body2" component="p">
              {str ? null : eror}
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
                  onChange={(e) => [
                    setValue('flightPurpose', !chek.c ? `${e.target.value}` : null),
                    setChek({ ...chek, c: !chek.c }),
                  ]}
                  checked={chek.c}
                  value="COMMERC"
                />
              }
              label="Коммерческие перевозки"
            />
            <Typography color="error.main" variant="body2" component="p">
              {str ? null : eror}
            </Typography>
          </>
        }
        RightInput={
          <>
            <FormControlLabel
              control={
                <Switch
                  onChange={(e) => [
                    setValue('flightPurpose', !chek.d ? `${e.target.value}` : null),
                    setChek({ ...chek, d: !chek.d }),
                  ]}
                  checked={chek.d}
                  value="TRAIN"
                />
              }
              label="Учебно-тренировочные полеты"
            />
            <Typography color="error.main" variant="body2" component="p">
              {str ? null : eror}
            </Typography>
          </>
        }
      />
    </>
  );
};
