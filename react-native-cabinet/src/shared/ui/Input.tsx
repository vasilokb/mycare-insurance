import { FC, useEffect, useState } from 'react';
import { StyleSheet, TextInput, TextInputProps, View } from 'react-native';

import Text from './Text';
import Gap from './Gap';

import { useTheme } from '../hooks';
import { ITheme } from '../consts';

export interface IInputProps extends TextInputProps {
  validate?: (value: string) => boolean;
  errorMsg?: string;
}

const Input: FC<IInputProps> = ({ validate, errorMsg, ...props }) => {
  const { colors } = useTheme();
  const [isFocused, setIsFocused] = useState<boolean>(props?.autoFocus ?? false);
  const [isTouched, setIsTouched] = useState<boolean>(false);
  const [error, setError] = useState<boolean>(false);

  const styles = getStyles(colors);

  const isInvalid = (error || (error && isFocused)) && isTouched;

  useEffect(() => {
    validate && props?.value && setError(!validate?.(props?.value));
  }, [props?.value]);

  return (
    <View style={styles.container}>
      <TextInput
        {...props}
        onFocus={(e) => {
          props?.onFocus?.(e);
          setIsFocused(true);
          !isTouched && setIsTouched(true);
        }}
        onBlur={(e) => {
          props?.onBlur?.(e);
          setIsFocused(false);
        }}
        style={[
          props?.style,
          styles.input,
          {
            borderColor: isInvalid
              ? colors.error
              : isFocused
              ? colors.primary
              : 'transparent',
          },
        ]}
      />
      <Gap y={3} />
      {isInvalid && (
        <Text color={colors.error} fontSize={12}>
          {errorMsg}
        </Text>
      )}
    </View>
  );
};

const getStyles = (colors: ITheme['colors']) =>
  StyleSheet.create({
    container: {
      width: '100%',
    },
    input: {
      borderWidth: 1,
      borderStyle: 'solid',
      borderRadius: 16,
      width: '100%',
      paddingHorizontal: 16,
      paddingVertical: 12,
      fontSize: 18,
      backgroundColor: colors.card,
    },
  });

export default Input;
