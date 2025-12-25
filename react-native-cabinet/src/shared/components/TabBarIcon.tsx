import React, { FC } from 'react';
import { StyleSheet, Text, View } from 'react-native';

import Icon from 'react-native-vector-icons/MaterialIcons';
import { ITheme, useTheme } from '../consts';

interface ITabBarIconProps {
  focused: boolean;
  color: string;
  name: string;
  route: string;
}

const TabBarIcon: FC<ITabBarIconProps> = ({ focused, name, route }) => {
  const { colors } = useTheme();
  const styles = getStyles(focused, colors);

  return (
    <View style={styles.container}>
      <Icon name={name} style={styles.icon} />
      {focused && (
        <Text key={route} style={styles.label}>
          {route}
        </Text>
      )}
    </View>
  );
};

const getStyles = (focused: boolean, colors: ITheme['colors']) =>
  StyleSheet.create({
    container: {
      alignItems: 'center',
      marginTop: focused ? 6 : -6,
    },
    icon: {
      fontSize: focused ? 22 : 28,
      color: focused ? colors.primary : colors.text,
    },
    label: {
      color: focused ? colors.primary : colors.text,
      fontSize: focused ? 12 : 14,
      width: '100%',
    },
  });

export default TabBarIcon;
