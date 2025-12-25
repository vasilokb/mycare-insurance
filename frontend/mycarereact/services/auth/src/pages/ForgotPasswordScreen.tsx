import React, { useState } from 'react';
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
import { AlertCircle, CheckCircle, Loader2 } from 'lucide-react';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/d1f289665efe8861d556e1ff8bc0017ff05d0780.png';

interface ForgotPasswordScreenProps {
  onBack: () => void;
}

type RecoveryStep = 'email' | 'success';

interface RecoveryState {
  email: string;
  step: RecoveryStep;
  isLoading: boolean;
  error: string;
  emailError?: string;
  showHint: boolean;
}

export const ForgotPasswordScreen = ({ onBack }: ForgotPasswordScreenProps) => {
  const [state, setState] = useState<RecoveryState>({
    email: '',
    step: 'email',
    isLoading: false,
    error: '',
    emailError: undefined,
    showHint: false,
  });

  const logAction = (action: string, details: Record<string, unknown>) => {
    console.log(`[Auth Log] ${new Date().toISOString()} - ${action}:`, details);
  };

  const validateEmailField = (email: string): string | undefined => {
    return validators.validateEmail(email, false);
  };

  const filterEmailInput = (value: string): string => {
    return value.replace(/[\s\u0400-\u04FF!#$%&()*+,/:;<=>?[\]^_{|}"`]/g, '');
  };

  const handleEmailChange = (value: string) => {
    const filteredValue = filterEmailInput(value);
    setState((prev) => {
      const emailError = validateEmailField(filteredValue);
      return {
        ...prev,
        email: filteredValue,
        emailError,
        error: '',
        showHint: filteredValue.length > 0,
      };
    });
  };

  const handleEmailBlur = () => {
    const emailError = validateEmailField(state.email);
    setState((prev) => ({
      ...prev,
      emailError,
      showHint: false,
    }));
  };

  const handleEmailFocus = () => {
    setState((prev) => ({
      ...prev,
      showHint: prev.email.length > 0,
    }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    const emailError = validateEmailField(state.email);
    if (emailError) {
      setState((prev) => ({ ...prev, emailError }));
      return;
    }

    setState((prev) => ({ ...prev, isLoading: true, error: '', emailError: undefined }));

    logAction('PASSWORD_RECOVERY_REQUEST', {
      email: state.email,
      timestamp: new Date().toISOString(),
    });

    authService
      .restorePassword(state.email)
      .then(() => {
        logAction('PASSWORD_RECOVERY_SENT', {
          email: state.email,
          timestamp: new Date().toISOString(),
        });

        setState((prev) => ({
          ...prev,
          step: 'success',
          isLoading: false,
        }));
      })
      .catch((error) => {
        const errorMessage =
          error.response?.status === 404
            ? 'Пользователь с таким email не найден'
            : error.response?.data?.message || 'Ошибка отправки. Попробуйте позже.';

        setState((prev) => ({
          ...prev,
          error: errorMessage,
          isLoading: false,
        }));
      });
  };

  const isFormValid = (): boolean => {
    const emailError = validateEmailField(state.email);
    return !emailError;
  };

  const renderEmailForm = () => (
    <div className='flex flex-col items-center space-y-10'>
      <div className='flex items-center justify-center'>
        <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
      </div>

      <Card className='mx-auto w-[500px]' style={{ fontFamily: 'Montserrat, sans-serif' }}>
        <CardHeader className='pb-4 text-center'>
          <CardTitle className='text-3xl'>Восстановление пароля</CardTitle>
        </CardHeader>
        <CardContent className='px-[50px] pb-[50px]'>
          <form onSubmit={handleSubmit} className='space-y-5'>
            <p className='text-center text-gray-600'>
              Введите email, указанный при регистрации. Мы отправим вам инструкцию по восстановлению
              пароля.
            </p>

            <div className='space-y-2'>
              <Label htmlFor='email'>E-mail</Label>
              <Input
                id='email'
                type='email'
                value={state.email}
                onChange={(e) => handleEmailChange(e.target.value)}
                onFocus={handleEmailFocus}
                onBlur={handleEmailBlur}
                disabled={state.isLoading}
                className={`h-12 ${state.emailError ? 'border-red-500' : ''}`}
                autoFocus
              />
              <div className='min-h-[20px]'>
                {state.showHint && !state.emailError && (
                  <p className='text-sm text-green-600'>
                    Введите email, указанный при создании аккаунта.
                  </p>
                )}
                {state.emailError && <p className='text-sm text-red-600'>{state.emailError}</p>}
              </div>
            </div>

            {state.error && (
              <Alert className='border-red-200 bg-red-50'>
                <AlertCircle className='h-4 w-4 text-red-600' />
                <AlertDescription className='text-red-700'>{state.error}</AlertDescription>
              </Alert>
            )}

            <Button
              type='submit'
              style={{ backgroundColor: '#A233B4' }}
              className='h-12 w-full text-white hover:opacity-90'
              disabled={state.isLoading || !isFormValid()}
            >
              {state.isLoading ? (
                <>
                  <Loader2 className='mr-2 h-4 w-4 animate-spin' />
                  Отправка...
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
              onClick={onBack}
              disabled={state.isLoading}
            >
              Назад ко входу
            </Button>
          </form>
        </CardContent>
      </Card>
    </div>
  );

  const renderSuccessMessage = () => (
    <div className='flex flex-col items-center space-y-10'>
      <div className='flex items-center justify-center'>
        <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
      </div>

      <Card className='mx-auto w-[500px]' style={{ fontFamily: 'Montserrat, sans-serif' }}>
        <CardHeader className='pb-4 text-center'>
          <div className='mb-6 flex items-center justify-center'>
            <CheckCircle className='h-16 w-16 text-green-500' />
          </div>
          <CardTitle className='text-3xl'>Письмо отправлено</CardTitle>
        </CardHeader>
        <CardContent className='px-[50px] pb-[50px]'>
          <div className='space-y-5'>
            <p className='text-center text-gray-600'>
              Инструкция по восстановлению пароля отправлена на адрес{' '}
              <span className='font-semibold'>{state.email}</span>
            </p>
            <p className='text-center text-sm text-gray-500'>
              Если письмо не пришло в течение нескольких минут, проверьте папку «Спам» или повторите
              попытку.
            </p>

            <Button
              type='button'
              style={{ backgroundColor: '#A233B4' }}
              className='h-12 w-full text-white hover:opacity-90'
              onClick={onBack}
            >
              Вернуться на страницу входа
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
          {state.step === 'email' && renderEmailForm()}
          {state.step === 'success' && renderSuccessMessage()}
        </div>
      </div>
    </div>
  );
};
