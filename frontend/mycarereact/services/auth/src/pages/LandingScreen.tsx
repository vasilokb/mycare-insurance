import React, { useState, useEffect } from 'react';
import validators from '../utils/validators';
import authService from '../api/authService';
import {
  Card,
  CardContent,
  CardHeader,
  CardTitle,
  Button,
  Input,
  Label,
  Alert,
  AlertDescription,
} from 'ui';
import { Eye, EyeOff, AlertCircle, Loader2 } from 'lucide-react';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/d1f289665efe8861d556e1ff8bc0017ff05d0780.png';
import googleAuthLogo from '../assets/5b8c833564355d0ffae5fd7aa349a5fdec6caef6.png';

interface LandingScreenProps {
  onRoleSelect?: () => void;
  onSetup2FA?: () => void;
  onForgotPassword?: () => void;
  onRegister?: () => void;
  initialStep?: AuthStep;
}

type AuthStep = 'login' | '2fa' | 'success';

interface ValidationErrors {
  email?: string;
  password?: string;
  code?: string;
}

interface ValidationHints {
  email?: string;
  password?: string;
}

interface AuthState {
  email: string;
  password: string;
  code: string;
  displayCode: string;
  step: AuthStep;
  isLoading: boolean;
  error: string;
  showPassword: boolean;
  validationErrors: ValidationErrors;
  validationHints: ValidationHints;
  showHints: {
    email: boolean;
    password: boolean;
  };
  hasInvalidCodeInput: boolean;
}

export const LandingScreen = ({
  onRoleSelect,
  onSetup2FA,
  onForgotPassword,
  onRegister,
  initialStep = 'login',
}: LandingScreenProps) => {
  const [authState, setAuthState] = useState<AuthState>({
    email: '',
    password: '',
    code: '',
    displayCode: '',
    step: initialStep,
    isLoading: false,
    error: '',
    showPassword: false,
    validationErrors: {},
    validationHints: {},
    showHints: {
      email: false,
      password: false,
    },
    hasInvalidCodeInput: false,
  });

  useEffect(() => {
    if (initialStep) {
      setAuthState((prev) => ({ ...prev, step: initialStep }));
    }
  }, [initialStep]);

  const logAction = (action: string, details: Record<string, unknown>) => {
    console.log(`[Auth Log] ${new Date().toISOString()} - ${action}:`, details);
  };

  const validateEmail = (email: string): string | undefined =>
    validators.validateEmail(email, false);

  const validatePassword = (password: string): string | undefined =>
    validators.validatePassword(password, false);

  const validateCode = (code: string): string | undefined => validators.validate2FACode(code);

  const isLoginFormValid = (): boolean => {
    const emailError = validateEmail(authState.email);
    const passwordError = validatePassword(authState.password);
    return !emailError && !passwordError;
  };

  const getEmailHint = (): string => {
    return 'Введите email, указанный при создании аккаунта.';
  };

  const getPasswordHint = (): string => {
    return 'Введите пароль.';
  };

  const filterEmailInput = (value: string): string => {
    return value.replace(/[\s\u0400-\u04FF!#$%&()*+,/:;<=>?[\]^_{|}"`]/g, '');
  };

  const filterPasswordInput = (value: string): string => {
    return value.replace(/[^\w#?!@$%^&*\-_]/g, '').replace(/[а-яА-ЯёЁ]/g, '');
  };

  const handleFieldChange = (field: keyof AuthState, value: string) => {
    let filteredValue = value;
    if (field === 'email') {
      filteredValue = filterEmailInput(value);
    } else if (field === 'password') {
      filteredValue = filterPasswordInput(value);
    }

    setAuthState((prev) => {
      const newState = { ...prev, [field]: filteredValue, error: '' };

      const newShowHints = { ...prev.showHints };
      const newValidationHints = { ...prev.validationHints };
      const newValidationErrors = { ...prev.validationErrors };

      if (field === 'email') {
        newShowHints.email = filteredValue.length > 0;
        if (filteredValue.length > 0) {
          newValidationHints.email = getEmailHint();
        } else {
          delete newValidationHints.email;
        }

        if (filteredValue.length === 0 || prev.validationErrors.email) {
          const emailError = validateEmail(filteredValue);
          if (emailError) {
            newValidationErrors.email = emailError;
          } else {
            delete newValidationErrors.email;
          }
        }
      }

      if (field === 'password') {
        newShowHints.password = filteredValue.length > 0;
        if (filteredValue.length > 0) {
          newValidationHints.password = getPasswordHint();
        } else {
          delete newValidationHints.password;
        }

        if (filteredValue.length === 0 || prev.validationErrors.password) {
          const passwordError = validatePassword(filteredValue);
          if (passwordError) {
            newValidationErrors.password = passwordError;
          } else {
            delete newValidationErrors.password;
          }
        }
      }

      if (field === 'code') {
        const codeError = validateCode(filteredValue);
        if (codeError) {
          newValidationErrors.code = codeError;
        } else {
          delete newValidationErrors.code;
        }
      }

      return {
        ...newState,
        validationErrors: newValidationErrors,
        validationHints: newValidationHints,
        showHints: newShowHints,
      };
    });
  };

  const handleFieldFocus = (field: 'email' | 'password') => {
    setAuthState((prev) => {
      const newShowHints = { ...prev.showHints };
      const newValidationHints = { ...prev.validationHints };

      if (field === 'email' && prev.email.length > 0) {
        newShowHints.email = true;
        newValidationHints.email = getEmailHint();
      }

      if (field === 'password' && prev.password.length > 0) {
        newShowHints.password = true;
        newValidationHints.password = getPasswordHint();
      }

      return {
        ...prev,
        validationHints: newValidationHints,
        showHints: newShowHints,
      };
    });
  };

  const handleFieldBlur = (field: 'email' | 'password') => {
    setAuthState((prev) => {
      const newValidationErrors = { ...prev.validationErrors };
      const newShowHints = { ...prev.showHints };
      const newValidationHints = { ...prev.validationHints };

      if (field === 'email') {
        const emailError = validateEmail(prev.email);
        if (emailError) {
          newValidationErrors.email = emailError;
        } else {
          delete newValidationErrors.email;
        }
        newShowHints.email = false;
        delete newValidationHints.email;
      }

      if (field === 'password') {
        const passwordError = validatePassword(prev.password);
        if (passwordError) {
          newValidationErrors.password = passwordError;
        } else {
          delete newValidationErrors.password;
        }
        newShowHints.password = false;
        delete newValidationHints.password;
      }

      return {
        ...prev,
        validationErrors: newValidationErrors,
        validationHints: newValidationHints,
        showHints: newShowHints,
      };
    });
  };

  const handleEmailPasswordSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    if (!isLoginFormValid()) {
      const emailError = validateEmail(authState.email);
      const passwordError = validatePassword(authState.password);

      setAuthState((prev) => ({
        ...prev,
        validationErrors: {
          email: emailError,
          password: passwordError,
        },
      }));
      return;
    }

    setAuthState((prev) => ({ ...prev, isLoading: true, error: '', validationErrors: {} }));

    logAction('LOGIN_ATTEMPT', {
      email: authState.email,
      timestamp: new Date().toISOString(),
    });

    authService
      .login({ email: authState.email, password: authState.password })
      .then((response) => {
        logAction('LOGIN_SUCCESS', {
          email: authState.email,
          userId: response.user.id,
          role: response.userRole,
          timestamp: new Date().toISOString(),
        });

        if (onRoleSelect) {
          onRoleSelect();
        }
      })
      .catch((error) => {
        logAction('LOGIN_FAILED', {
          email: authState.email,
          reason: error.response?.data?.message || error.message,
          timestamp: new Date().toISOString(),
        });

        const errorMessage =
          error.response?.status === 401
            ? 'Неверный email или пароль'
            : error.response?.status === 403
              ? 'Доступ заблокирован'
              : error.response?.data?.message || 'Ошибка авторизации. Попробуйте позже.';

        setAuthState((prev) => ({
          ...prev,
          error: errorMessage,
          isLoading: false,
        }));
      });
  };

  const handle2FACodeChange = (value: string) => {
    const hasNonDigits = /[^\d\s]/.test(value);

    const digitsOnly = value.replace(/\D/g, '').slice(0, 6);

    let formattedCode = digitsOnly;
    if (digitsOnly.length > 3) {
      formattedCode = digitsOnly.slice(0, 3) + ' ' + digitsOnly.slice(3);
    }

    handleFieldChange('code', digitsOnly);

    setAuthState((prev) => ({
      ...prev,
      displayCode: formattedCode,
      hasInvalidCodeInput: hasNonDigits,
    }));
  };

  const handle2FASubmit = () => {
    if (authState.code.length === 6) {
      setAuthState((prev) => ({ ...prev, isLoading: true }));

      logAction('2FA_ATTEMPT', {
        email: authState.email,
        timestamp: new Date().toISOString(),
      });

      setTimeout(() => {
        logAction('2FA_SUCCESS', {
          email: authState.email,
          timestamp: new Date().toISOString(),
        });
        logAction('USER_AUTHENTICATED', {
          email: authState.email,
          timestamp: new Date().toISOString(),
          sessionId: 'session_' + Date.now(),
        });

        if (onRoleSelect) {
          onRoleSelect();
        }
      }, 1000);
    }
  };

  const handleForgotPassword = () => {
    logAction('FORGOT_PASSWORD_CLICK', {
      email: authState.email,
      timestamp: new Date().toISOString(),
    });
    if (onForgotPassword) {
      onForgotPassword();
    }
  };

  const renderLoginForm = () => (
    <div className='flex flex-col items-center space-y-10'>
      <div className='flex items-center justify-center'>
        <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
      </div>

      <div className='flex flex-col items-center'>
        <Card className='mx-auto w-[500px]' style={{ fontFamily: 'Montserrat, sans-serif' }}>
          <CardHeader className='pb-4 text-center'>
            <CardTitle className='text-3xl'>Авторизация</CardTitle>
          </CardHeader>
          <CardContent className='px-[50px]'>
            <form onSubmit={handleEmailPasswordSubmit} className='space-y-5'>
              <div className='space-y-2'>
                <Label htmlFor='email'>E-mail</Label>
                <Input
                  id='email'
                  type='email'
                  value={authState.email}
                  onChange={(e) => handleFieldChange('email', e.target.value)}
                  onFocus={() => handleFieldFocus('email')}
                  onBlur={() => handleFieldBlur('email')}
                  disabled={authState.isLoading}
                  className={`h-12 ${authState.validationErrors.email ? 'border-red-500' : ''}`}
                />
                <div className='min-h-[20px]'>
                  {authState.showHints.email &&
                    authState.validationHints.email &&
                    !authState.validationErrors.email && (
                      <p className='text-sm text-green-600'>{authState.validationHints.email}</p>
                    )}
                  {authState.validationErrors.email && (
                    <p className='text-sm text-red-600'>{authState.validationErrors.email}</p>
                  )}
                </div>
              </div>

              <div className='space-y-2'>
                <Label htmlFor='password'>Пароль</Label>
                <div className='relative'>
                  <Input
                    id='password'
                    type={authState.showPassword ? 'text' : 'password'}
                    value={authState.password}
                    onChange={(e) => handleFieldChange('password', e.target.value)}
                    onFocus={() => handleFieldFocus('password')}
                    onBlur={() => handleFieldBlur('password')}
                    disabled={authState.isLoading}
                    className={`h-12 pr-12 ${authState.validationErrors.password ? 'border-red-500' : ''}`}
                  />
                  <Button
                    type='button'
                    variant='ghost'
                    size='sm'
                    className='absolute right-0 top-0 h-12 px-3 hover:bg-transparent'
                    onClick={() =>
                      setAuthState((prev) => ({ ...prev, showPassword: !prev.showPassword }))
                    }
                    disabled={authState.isLoading}
                  >
                    {authState.showPassword ? (
                      <EyeOff className='h-4 w-4 text-gray-500' />
                    ) : (
                      <Eye className='h-4 w-4 text-gray-500' />
                    )}
                  </Button>
                </div>
                <div className='min-h-[20px]'>
                  {authState.showHints.password &&
                    authState.validationHints.password &&
                    !authState.validationErrors.password && (
                      <p className='text-sm text-green-600'>{authState.validationHints.password}</p>
                    )}
                  {authState.validationErrors.password && (
                    <p className='text-sm text-red-600'>{authState.validationErrors.password}</p>
                  )}
                </div>
              </div>

              {authState.error && (
                <Alert className='border-red-200 bg-red-50'>
                  <AlertCircle className='h-4 w-4 text-red-600' />
                  <AlertDescription className='text-red-700'>{authState.error}</AlertDescription>
                </Alert>
              )}

              <Button
                type='submit'
                style={{ backgroundColor: '#A233B4' }}
                className='h-12 w-full text-white hover:opacity-90'
                disabled={authState.isLoading || !isLoginFormValid()}
              >
                {authState.isLoading ? (
                  <>
                    <Loader2 className='mr-2 h-4 w-4 animate-spin' />
                    Проверка...
                  </>
                ) : (
                  'Войти'
                )}
              </Button>

              <Button
                type='button'
                variant='link'
                style={{ color: '#A233B4' }}
                className='w-full hover:opacity-80'
                onClick={handleForgotPassword}
                disabled={authState.isLoading}
              >
                Забыли пароль?
              </Button>

              <div className='mt-4 text-center'>
                <span className='text-sm text-gray-600'>Нет аккаунта? </span>
                <Button
                  type='button'
                  variant='link'
                  style={{ color: '#A233B4' }}
                  className='p-0 text-sm hover:opacity-80'
                  onClick={() => onRegister?.()}
                  disabled={authState.isLoading}
                >
                  Зарегистрироваться
                </Button>
              </div>
            </form>
          </CardContent>
        </Card>

        {onSetup2FA && (
          <div style={{ marginTop: '40px' }}>
            <Button
              type='button'
              variant='outline'
              onClick={onSetup2FA}
              className='h-12 px-6'
              style={{
                borderColor: '#A233B4',
                color: '#A233B4',
                backgroundColor: 'white',
              }}
            >
              Подключение 2FA
            </Button>
          </div>
        )}
      </div>
    </div>
  );

  const render2FAForm = () => (
    <div className='flex flex-col items-center space-y-10'>
      <div className='flex items-center justify-center'>
        <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
      </div>

      <Card className='mx-auto w-[500px]' style={{ fontFamily: 'Montserrat, sans-serif' }}>
        <CardHeader className='pb-6 pt-8 text-center'>
          <div className='mb-6 flex items-center justify-center'>
            <img src={googleAuthLogo} alt='Google Authenticator' className='h-16 w-16' />
          </div>

          <CardTitle className='text-3xl text-black'>Подтверждение входа</CardTitle>
        </CardHeader>
        <CardContent className='px-[50px] pb-[70px]'>
          <div className='space-y-5'>
            <div className='space-y-2'>
              <Label htmlFor='code'>Введите код из приложения</Label>
              <Input
                id='code'
                type='text'
                value={authState.displayCode || ''}
                onChange={(e) => handle2FACodeChange(e.target.value)}
                className='h-12 text-center text-2xl tracking-widest'
                maxLength={7}
                autoFocus
              />
              {authState.hasInvalidCodeInput && (
                <p className='text-sm text-red-600'>Код должен содержать только 6 цифр</p>
              )}
            </div>

            <Button
              onClick={handle2FASubmit}
              disabled={authState.isLoading || authState.code.length !== 6}
              style={{ backgroundColor: '#A233B4' }}
              className='h-12 w-full text-white hover:opacity-90 disabled:opacity-50'
            >
              {authState.isLoading ? (
                <>
                  <Loader2 className='mr-2 h-4 w-4 animate-spin' />
                  Проверка...
                </>
              ) : (
                'Отправить'
              )}
            </Button>

            <Button
              type='button'
              variant='outline'
              style={{
                borderColor: '#A233B4',
                color: '#A233B4',
                backgroundColor: 'white',
              }}
              className='h-12 w-full hover:bg-gray-50'
              onClick={() =>
                setAuthState((prev) => ({
                  ...prev,
                  step: 'login',
                  code: '',
                  displayCode: '',
                  error: '',
                  validationErrors: {},
                }))
              }
              disabled={authState.isLoading}
            >
              Назад ко входу
            </Button>
          </div>
        </CardContent>
      </Card>
    </div>
  );

  return (
    <div
      className='relative flex min-h-screen flex-1 items-center justify-center p-6'
      style={{
        backgroundImage: `url(${backgroundImage})`,
        backgroundSize: 'cover',
        backgroundPosition: 'center',
        backgroundRepeat: 'no-repeat',
      }}
    >
      <div className='absolute inset-0' style={{ backgroundColor: 'rgba(255, 255, 255, 0.6)' }} />

      <div className='relative z-10 mx-auto w-full max-w-6xl'>
        <div className='flex justify-center'>
          {authState.step === 'login' && renderLoginForm()}
          {authState.step === '2fa' && render2FAForm()}
        </div>
      </div>
    </div>
  );
};
