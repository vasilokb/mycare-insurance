// components/TextFieldInputProps.tsx
import { ReactNode } from 'react';
import { TextFieldProps, Grid2 } from '@mui/material';
import InfoPopover from '../InfoPopover';
import SuccessMark from '../SuccessMark';

export const InputWithInfo = ({
  info,
  invalid,
  value,
  bg = 'box',
  slotProps,
}: {
  info?: ReactNode;
  invalid: boolean;
  value: unknown;
  bg?: 'box' | 'default' | 'paper';
  slotProps?: TextFieldProps['slotProps'];
}) => {
  return {
    ...slotProps?.input,
    sx: { backgroundColor: `background.${bg}` },
    endAdornment: info ? (
      <>
        <Grid2 marginLeft='5px' alignItems='center' justifyContent='end' container>
          <SuccessMark isSuccess={!invalid && !!value} />
        </Grid2>
        <Grid2 alignItems='center' justifyContent='end' container>
          <InfoPopover info={info} />
        </Grid2>
      </>
    ) : (
      <Grid2 container alignItems='center' justifyContent='end'>
        <SuccessMark isSuccess={!invalid && !!value} />
      </Grid2>
    ),
  };
};
