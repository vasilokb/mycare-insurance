import { FC } from 'react';
import { TextField, TextFieldProps } from '@mui/material';
import HelperText from '../HelperText';

export interface ValidatedTextFieldProps extends Omit<TextFieldProps, 'helperText'> {
  helperText?: string;
  isError?: boolean;
  isHint?: boolean;
}

const ValidatedTextField: FC<ValidatedTextFieldProps> = ({
  helperText,
  isError,
  isHint,
  ...props
}) => {
  const getHelperTextComponent = () => {
    if (!helperText) return undefined;

    if (isError) {
      return <HelperText text={helperText} type='error' />;
    }
    if (isHint) {
      return <HelperText text={helperText} type='hint' />;
    }
    return helperText;
  };

  return (
    <TextField
      {...props}
      helperText={getHelperTextComponent()}
      FormHelperTextProps={{
        sx: {
          marginLeft: 0,
          marginTop: '4px',
        },
      }}
    />
  );
};

export { ValidatedTextField };
export default ValidatedTextField;
