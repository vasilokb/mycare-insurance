import React, { FC, ReactNode } from 'react';
import { StatusBar, StyleSheet } from 'react-native';
import { useTheme } from '@react-navigation/native';
import { SafeAreaProvider, SafeAreaView } from 'react-native-safe-area-context';

import { Header, IHeaderProps } from '@/shared/components';
import { HORIZONTAL_PADDING } from '@/shared/consts';

const STYLES = ['dark-content', 'light-content'] as const;

interface IProps extends IHeaderProps {
  children: ReactNode;
}

const LayoutProvider: FC<IProps> = ({ children, ...headerProps }) => {
  const { dark, colors } = useTheme();

  return (
    <SafeAreaProvider style={styles.provider}>
      <StatusBar barStyle={STYLES[dark ? 1 : 0]} backgroundColor={colors.background} />
      <Header {...headerProps} />
      <SafeAreaView style={styles.container}>{children}</SafeAreaView>
    </SafeAreaProvider>
  );
};

const styles = StyleSheet.create({
  provider: {
    flex: 1,
  },
  container: {
    flex: 1,
    alignItems: 'flex-start',
    paddingHorizontal: HORIZONTAL_PADDING,
  },
});

export default LayoutProvider;
