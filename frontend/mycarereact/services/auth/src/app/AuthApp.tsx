import React, { useState, useEffect } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import {
  LandingScreen,
  RoleSelectionScreen,
  TwoFactorSetupScreen,
  ForgotPasswordScreen,
  RegistrationScreen,
  EmailConfirmationScreen,
} from '../pages';
import { authRoutes } from '../router/routes';
import type { RegistrationFormData } from '../pages/RegistrationScreen';

type Screen =
  | 'login'
  | 'register'
  | 'emailConfirmation'
  | 'roleSelection'
  | 'twoFactorSetup'
  | 'forgotPassword';

export const AuthApp = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const [currentScreen, setCurrentScreen] = useState<Screen>('login');
  const [registrationEmail, setRegistrationEmail] = useState('');

  useEffect(() => {
    if (location.pathname === authRoutes.register) {
      setCurrentScreen('register');
    } else if (location.pathname === authRoutes.emailConfirmation) {
      setCurrentScreen('emailConfirmation');
    } else if (location.pathname === authRoutes.roleSelection) {
      setCurrentScreen('roleSelection');
    } else if (location.pathname === authRoutes.twoFactorSetup) {
      setCurrentScreen('twoFactorSetup');
    } else if (location.pathname === authRoutes.forgotPassword) {
      setCurrentScreen('forgotPassword');
    } else {
      setCurrentScreen('login');
    }
  }, [location.pathname]);

  const handleRoleSelect = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.roleSelection);
    } else {
      setCurrentScreen('roleSelection');
    }
  };

  const handleSetup2FA = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.twoFactorSetup);
    } else {
      setCurrentScreen('twoFactorSetup');
    }
  };

  const handleBackToLogin = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.login);
    } else {
      setCurrentScreen('login');
    }
  };

  const handleRoleSelected = (role: string) => {
    console.log('Role selected:', role);
    if (typeof navigate === 'function') {
      navigate('/'); // Navigate to home or specific role dashboard
    }
  };

  const handle2FAComplete = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.login);
    } else {
      setCurrentScreen('login');
    }
  };

  const handleForgotPassword = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.forgotPassword);
    } else {
      setCurrentScreen('forgotPassword');
    }
  };

  const handleRegister = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.register);
    } else {
      setCurrentScreen('register');
    }
  };

  const handleRegistrationComplete = (formData: RegistrationFormData) => {
    console.log('Registration completed with data:', formData);
    setRegistrationEmail(formData.email);
    if (typeof navigate === 'function') {
      navigate(authRoutes.emailConfirmation);
    } else {
      setCurrentScreen('emailConfirmation');
    }
  };

  const handleEmailConfirmed = () => {
    if (typeof navigate === 'function') {
      navigate(authRoutes.twoFactorSetup);
    } else {
      setCurrentScreen('twoFactorSetup');
    }
  };

  return (
    <>
      {currentScreen === 'login' && (
        <LandingScreen
          onRoleSelect={handleRoleSelect}
          onSetup2FA={handleSetup2FA}
          onForgotPassword={handleForgotPassword}
          onRegister={handleRegister}
        />
      )}
      {currentScreen === 'register' && (
        <RegistrationScreen onComplete={handleRegistrationComplete} onBack={handleBackToLogin} />
      )}
      {currentScreen === 'emailConfirmation' && (
        <EmailConfirmationScreen email={registrationEmail} onConfirm={handleEmailConfirmed} />
      )}
      {currentScreen === 'roleSelection' && (
        <RoleSelectionScreen onRoleSelect={handleRoleSelected} />
      )}
      {currentScreen === 'twoFactorSetup' && (
        <TwoFactorSetupScreen onBack={handleBackToLogin} onComplete={handle2FAComplete} />
      )}
      {currentScreen === 'forgotPassword' && <ForgotPasswordScreen onBack={handleBackToLogin} />}
    </>
  );
};
