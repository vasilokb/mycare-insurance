import { useTheme } from '@react-navigation/native';
import React, { FC } from 'react';
import { Text, TextProps } from 'react-native';

export interface ITextProps extends TextProps {
  color?: string;
  fontSize?: number;
  center?: boolean;
}

const DEFAULT_FONT_SIZE = 18;

const MyText: FC<ITextProps> = (props) => {
  const { colors, fonts } = useTheme();

  return (
    <Text
      {...props}
      style={[
        props?.style,
        {
          fontSize: props?.fontSize ?? DEFAULT_FONT_SIZE,
          color: props?.color ?? colors.text,
          fontFamily: fonts.regular.fontFamily,
          fontWeight: '400',
          lineHeight: (props?.fontSize ?? DEFAULT_FONT_SIZE) * 1.4,
          textAlign:
            (props?.style as { textAlign: string })?.textAlign ?? props?.center
              ? 'center'
              : 'left',
        },
      ]}
    />
  );
};

export default MyText;
