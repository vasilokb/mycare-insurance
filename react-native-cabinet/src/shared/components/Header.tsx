import React, { FC, ReactNode } from 'react';
import { StyleSheet, Text, TextProps, View } from 'react-native';

import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { useTheme } from '@react-navigation/native';

import { GoToBtn } from '../ui';
import { HEADER_HEIGHT } from '../consts';
import { useAuth } from '@/entities/auth';

export interface IHeaderProps {
  title: string;
  titleProps?: TextProps;

  leftAction?: ReactNode;
  rightAction?: ReactNode;
  goBack?: boolean;
}

const Header: FC<IHeaderProps> = ({
  title,
  titleProps,
  leftAction,
  rightAction,
  goBack,
}) => {
  const { top } = useSafeAreaInsets();
  const { colors } = useTheme();
  const { user } = useAuth();

  return (
    <>
      <View style={[styles.header, { top, backgroundColor: colors.card }]}>
        <View>{goBack ? <GoToBtn /> : leftAction}</View>
        <View>
          <Text
            {...titleProps}
            style={[titleProps?.style, styles.title, { color: colors.text }]}
          >
            {title}
          </Text>
        </View>
        <View>
          {rightAction ??
            (!!user && <GoToBtn route={'Notifications'} iconName='notifications' />)}
        </View>
      </View>
      <View style={{ height: HEADER_HEIGHT }} />
    </>
  );
};

const styles = StyleSheet.create({
  header: {
    position: 'absolute',
    top: 0,
    left: 0,
    right: 0,
    height: HEADER_HEIGHT,

    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingHorizontal: 20,
  },
  title: {
    fontSize: 20,
    fontWeight: '500',
  },
});

export default Header;
