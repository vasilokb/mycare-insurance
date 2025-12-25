import { useTheme } from '@react-navigation/native';
import React, { FC } from 'react';
import { TextProps } from 'react-native';
import Animated, { AnimatedProps } from 'react-native-reanimated';

interface IProps extends AnimatedProps<TextProps> {
  color?: string;
  fontSize?: number;
}

const MyText: FC<IProps> = (props) => {
  const { colors, fonts } = useTheme();

  return (
    <Animated.Text
      {...props}
      style={[
        props?.style,
        {
          fontSize: props?.fontSize ?? 18,
          color: props?.color ?? colors.text,
          fontFamily: fonts.regular.fontFamily,
          fontWeight: '400',
        },
      ]}
    />
  );
};

export default MyText;
