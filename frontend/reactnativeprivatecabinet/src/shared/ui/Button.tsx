import React, { FC } from 'react';
import { StyleSheet, TouchableOpacity, TouchableOpacityProps } from 'react-native';
import Text, { ITextProps } from './Text';
import { Theme, useTheme } from '@react-navigation/native';

interface IProps extends TouchableOpacityProps {
  primary?: boolean;
  textProps?: ITextProps;
  isLoading?: boolean;
  loadingText?: string;
}

const Button: FC<IProps> = ({
  isLoading,
  loadingText = 'Пробуем...',
  textProps,
  primary,
  ...props
}) => {
  const { colors } = useTheme();
  const styles = getStyles(colors);

  return (
    <TouchableOpacity
      {...props}
      style={[
        props?.style,
        styles.btn,
        { opacity: isLoading ? 0.8 : 1 },
        primary ? styles.primary : styles.common,
      ]}
    >
      <Text center color={primary ? '#fff' : colors.primary} fontSize={20}>
        {isLoading ? loadingText : props?.children}
      </Text>
    </TouchableOpacity>
  );
};

const getStyles = (colors: Theme['colors']) =>
  StyleSheet.create({
    btn: {
      borderRadius: 16,
      width: '100%',
      paddingHorizontal: 16,
      paddingVertical: 12,
      borderWidth: 1,
      borderStyle: 'solid',
    },
    common: {
      borderColor: colors.primary,
    },
    primary: {
      borderColor: 'transparent',
      backgroundColor: colors.primary,
    },
  });

export default Button;
