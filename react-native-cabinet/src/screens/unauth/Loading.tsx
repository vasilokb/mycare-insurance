import { AnimatedText } from '@/shared/ui';
import { useTheme } from '@react-navigation/native';
import { StyleSheet, View } from 'react-native';
import Animated, { FadeInDown, FadeOutUp } from 'react-native-reanimated';

import Icon from 'react-native-vector-icons/MaterialIcons';

const LoadingScreen = () => {
  const { colors } = useTheme();

  return (
    <View style={styles.contianer}>
      <AnimatedText fontSize={80} entering={FadeInDown} exiting={FadeOutUp}>
        My Care
      </AnimatedText>
      <Animated.View entering={FadeInDown.delay(350)} exiting={FadeOutUp.delay(250)}>
        <Icon name='health-and-safety' size={170} color={colors.primary} />
      </Animated.View>
    </View>
  );
};

const styles = StyleSheet.create({
  contianer: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});

export default LoadingScreen;
