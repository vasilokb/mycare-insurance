import { FC } from 'react';
import { StyleSheet, Text, TouchableOpacity } from 'react-native';
import { useNavigation, useTheme } from '@react-navigation/native';

import Icon from 'react-native-vector-icons/MaterialIcons';
import { TRouteName } from '../types';

interface IProps {
  route?: string;
  text?: string;
  bg?: 'card' | 'background' | 'transparent';
  iconName?: string;
}

const GoToBtn: FC<IProps> = ({ route, text, iconName, bg = 'transparent' }) => {
  const { navigate, canGoBack, goBack } = useNavigation();
  const { colors } = useTheme();

  return (
    <TouchableOpacity
      style={
        bg === 'transparent'
          ? undefined
          : [styles.button, { backgroundColor: colors[bg] }]
      }
      onPress={() =>
        route ? navigate(route as TRouteName as never) : canGoBack() && goBack()
      }
    >
      <Text>
        {text ?? (
          <Icon name={iconName ?? 'keyboard-backspace'} size={24} color={colors.text} />
        )}
      </Text>
    </TouchableOpacity>
  );
};

const styles = StyleSheet.create({
  button: {
    padding: 12,
    borderRadius: '100%',
  },
});

export default GoToBtn;
