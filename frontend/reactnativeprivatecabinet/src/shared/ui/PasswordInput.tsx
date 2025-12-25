import { FC, useState } from 'react';
import { StyleSheet, View } from 'react-native';

import Icon from 'react-native-vector-icons/MaterialCommunityIcons';

import Input, { IInputProps } from './Input';

const PasswordInput: FC<IInputProps> = (props) => {
  const [isVisible, setIsVisible] = useState<boolean>(true);

  const onChangeVisibility = () => {
    setIsVisible((prev) => !prev);
  };

  return (
    <View style={styles.container}>
      <Input {...props} style={[styles.input, props.style]} secureTextEntry={isVisible} />
      <Icon
        style={styles.icon}
        name={'eye' + (isVisible ? '' : '-off')}
        onPress={onChangeVisibility}
      />
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    position: 'relative',
  },
  input: {
    paddingRight: 52,
  },
  icon: {
    position: 'absolute',
    top: 8,
    right: 12,
    fontSize: 32,
  },
});

export default PasswordInput;
