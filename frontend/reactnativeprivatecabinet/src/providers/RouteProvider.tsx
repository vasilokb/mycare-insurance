import { FC, useEffect, useState } from 'react';
import { NavigationContainer } from '@react-navigation/native';
import {
  createNativeStackNavigator,
  NativeStackNavigationOptions,
} from '@react-navigation/native-stack';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';

import { RootStackParamList } from '@/shared/types';
import { TabBarIcon } from '@/shared/components';

import { Screens, Tabs, UnauthScreens } from '../screens';
import { StyleSheet, TouchableOpacityProps, useColorScheme } from 'react-native';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { tabList } from '@/screens/tabs';
import { darkTheme, lightTheme, TAB_HEIGHT } from '@/shared/consts';
import { TouchableOpacity } from 'react-native';
import { useAuth } from '@/entities/auth';

export const Stack = createNativeStackNavigator<RootStackParamList>();
const Tab = createBottomTabNavigator();

const stackOptions = {
  headerShown: false,
  animation: 'slide_from_right',
} as NativeStackNavigationOptions;

const TabsStack: FC = () => {
  const marginBottom = useSafeAreaInsets().bottom + 12;

  return (
    <Tab.Navigator
      screenOptions={{
        headerShown: false,
        animation: 'shift',
        tabBarStyle: [styles.tabBar, { marginBottom }],
        tabBarShowLabel: false,
        tabBarButton(props) {
          return <TouchableOpacity {...(props as TouchableOpacityProps)} />;
        },
      }}
    >
      {tabList.map(({ icon, route, name }) => (
        <Tab.Screen
          key={name}
          options={{
            tabBarIcon: (props) => <TabBarIcon {...props} route={route} name={icon} />,
          }}
          name={name}
          component={Tabs[name as keyof typeof Tabs]}
        />
      ))}
    </Tab.Navigator>
  );
};

export const PublicStack: FC = () => {
  return (
    <Stack.Navigator screenOptions={stackOptions}>
      <Stack.Screen name={'Home'} component={TabsStack} />
      <Stack.Screen name={'Notifications'} component={Screens.Notifications} />
    </Stack.Navigator>
  );
};

export const PrivateStack: FC = () => {
  return (
    <Stack.Navigator
      screenOptions={{ headerShown: false, animation: 'slide_from_bottom' }}
    >
      <Stack.Screen name={'Login'} component={UnauthScreens.Login} />
    </Stack.Navigator>
  );
};

export const LoadingStack: FC = () => {
  return (
    <Stack.Navigator screenOptions={{ headerShown: false }}>
      <Stack.Screen name={'Loading'} component={UnauthScreens.Loading} />
    </Stack.Navigator>
  );
};

export const RouteProvider = () => {
  const [loading, setLoading] = useState(true);
  const scheme = useColorScheme();
  const { user } = useAuth();

  useEffect(() => {
    if (loading) {
      setTimeout(() => {
        setLoading(false);
      }, 1500);
    }
  }, []);

  return (
    <NavigationContainer theme={scheme === 'dark' ? darkTheme : lightTheme}>
      {
        loading ? (
          <LoadingStack />
        ) : // <Stack.Navigator
        //   screenOptions={stackOptions}
        //   initialRouteName={!user ? 'Login' : 'Home'}
        // >
        !user ? (
          <PrivateStack />
        ) : (
          <PublicStack />
        )
        // <PublicStack />
        // </Stack.Navigator>
      }
    </NavigationContainer>
  );
};

const styles = StyleSheet.create({
  tabBar: {
    marginHorizontal: 12,
    borderRadius: 16,
    height: TAB_HEIGHT,
    flexDirection: 'row',
    alignItems: 'center',
    borderColor: 'transparent',
  },
});
