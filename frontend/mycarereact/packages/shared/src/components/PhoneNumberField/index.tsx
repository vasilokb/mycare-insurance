import { FC, memo, ReactNode, useCallback } from 'react';

import { Grid, TextField, TextFieldProps, TextFieldSlotsAndSlotProps } from '@mui/material';
import { useController, UseControllerProps } from 'react-hook-form';
import ReactInputMask, { BeforeMaskedStateChangeStates, InputState } from 'react-input-mask';

import SuccessMark from '../SuccessMark';
import InfoPopover from '../InfoPopover';

import { FORM_FIELD_LABELS } from '../../consts';

export interface IPhoneFieldProps extends UseControllerProps {
  info?: ReactNode;
  bg?: 'box' | 'default' | 'paper';
  hideOnEmpty?: boolean; // можно ли стереть +
  slotProps?: TextFieldSlotsAndSlotProps<TextFieldProps>['slotProps'];
}

const PhoneNumberField: FC<IPhoneFieldProps> = (props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController({ ...props, rules: { ...props.rules, pattern: /[0-9]*/ } });
  const label = FORM_FIELD_LABELS[props.name];

  const beforeMaskedStateChange = useCallback(
    (states: BeforeMaskedStateChangeStates): InputState | undefined => {
      if (!props?.hideOnEmpty) return states.nextState;
      if (
        ((states?.nextState as InputState & { enteredString?: string })?.enteredString?.length ??
          0) === 0 &&
        !!states?.previousState &&
        states?.nextState?.selection?.end === 3
      ) {
        return {
          selection: states.nextState.selection,
          value: '',
        } as InputState;
      } else return states.nextState;
    },
    [props?.hideOnEmpty]
  );
  return (
    <ReactInputMask
      {...field}
      value={field.value as string}
      mask='+7(999)999-99-99'
      disabled={props?.disabled}
      beforeMaskedStateChange={beforeMaskedStateChange}
    >
      <TextField
        error={invalid}
        helperText={error?.message}
        type='text'
        disabled={props?.disabled}
        label={(label ?? 'Номер телефона') + (isOptional ? '' : '*')}
        variant='outlined'
        sx={{ width: '100%' }}
        slotProps={{
          ...props?.slotProps,
          input: {
            ...props?.slotProps?.input,
            sx: { backgroundColor: `background.${props?.bg ?? 'box'}` },
            endAdornment: (
              <Grid
                sx={{ width: 'fit-content' }}
                flexWrap='nowrap'
                alignItems='center'
                justifyContent='end'
                container
              >
                <SuccessMark isSuccess={!invalid && !!field.value} />
                {props?.info && <InfoPopover info={props?.info} />}
              </Grid>
            ),
          },
        }}
      />
    </ReactInputMask>
  );
};

export default memo(PhoneNumberField);
