import { useState } from 'react';
import validators from '../utils/validators';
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
import { AlertCircle, Smartphone } from 'lucide-react';
import { QRCodeSVG } from 'qrcode.react';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/d1f289665efe8861d556e1ff8bc0017ff05d0780.png';

interface TwoFactorSetupScreenProps {
  onBack: () => void;
  onComplete: () => void;
}

export const TwoFactorSetupScreen = ({ onBack, onComplete }: TwoFactorSetupScreenProps) => {
  const [code, setCode] = useState('');
  const [displayCode, setDisplayCode] = useState('');
  const [error, setError] = useState('');
  const [isVerifying, setIsVerifying] = useState(false);
  const [hasInvalidInput, setHasInvalidInput] = useState(false);

  const secret = 'JBSWY3DPEHPK3PXP';
  const email = 'user@example.com';
  const issuer = 'MyCare';

  const otpAuthUrl = `otpauth://totp/${issuer}:${email}?secret=${secret}&issuer=${issuer}`;

  const handleCodeChange = (value: string) => {
    const hasNonDigits = /[^\d\s]/.test(value);
    setHasInvalidInput(hasNonDigits);

    const digitsOnly = value.replace(/\D/g, '').slice(0, 6);

    let formattedCode = digitsOnly;
    if (digitsOnly.length > 3) {
      formattedCode = digitsOnly.slice(0, 3) + ' ' + digitsOnly.slice(3);
    }

    setCode(digitsOnly);
    setDisplayCode(formattedCode);
    setError('');
  };

  const handleVerifyCode = () => {
    const err = validators.validate2FACode(code);
    if (err) {
      setError(err);
      return;
    }

    setIsVerifying(true);
    setError('');

    setTimeout(() => {
      const isValid = code !== '000000';

      if (isValid) {
        onComplete();
      } else {
        setError('Неверный одноразовый пароль. Попробуйте снова.');
        setCode('');
        setDisplayCode('');
      }

      setIsVerifying(false);
    }, 1000);
  };

  const isCodeComplete = code.length === 6;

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
        <div className='flex flex-col items-center space-y-10'>
          <div className='flex items-center justify-center'>
            <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
          </div>

          <Card className='mx-auto w-[600px]' style={{ fontFamily: 'Montserrat, sans-serif' }}>
            <CardHeader className='pb-4 text-center'>
              <CardTitle className='text-3xl'>Подключение Google Authenticator</CardTitle>
            </CardHeader>
            <CardContent className='px-[50px] pb-[50px]'>
              <div className='space-y-5'>
                <div className='flex flex-col items-center space-y-4'>
                  <div className='rounded-lg border-2 border-gray-200 bg-white p-4'>
                    <QRCodeSVG value={otpAuthUrl} size={200} level='M' includeMargin={false} />
                  </div>

                  <p className='max-w-md text-center text-gray-600'>
                    Отсканируйте QR-код в приложении Google Authenticator, чтобы подключить
                    двухфакторную аутентификацию
                  </p>
                </div>

                <div className='space-y-3 rounded-lg bg-gray-50 p-4'>
                  <div className='flex items-center gap-2 text-sm text-gray-700'>
                    <Smartphone className='h-4 w-4' />
                    <span>Скачать Google Authenticator:</span>
                  </div>
                  <div className='ml-6 flex gap-3'>
                    <a
                      href='https://play.google.com/store/apps/details?id=com.google.android.apps.authenticator2'
                      target='_blank'
                      rel='noopener noreferrer'
                      className='text-sm text-blue-600 hover:underline'
                    >
                      Android
                    </a>
                    <span className='text-gray-400'>|</span>
                    <a
                      href='https://apps.apple.com/app/google-authenticator/id388497605'
                      target='_blank'
                      rel='noopener noreferrer'
                      className='text-sm text-blue-600 hover:underline'
                    >
                      iOS
                    </a>
                  </div>
                </div>

                <div className='space-y-2'>
                  <Label htmlFor='code'>Введите код из приложения</Label>
                  <Input
                    id='code'
                    type='text'
                    value={displayCode}
                    onChange={(e) => handleCodeChange(e.target.value)}
                    className='h-12 text-center text-2xl tracking-widest'
                    maxLength={7}
                    placeholder='000 000'
                    disabled={isVerifying}
                  />
                  {hasInvalidInput && (
                    <p className='text-sm text-red-600'>Код должен содержать только 6 цифр</p>
                  )}
                </div>

                {error && (
                  <Alert className='border-red-200 bg-red-50'>
                    <AlertCircle className='h-4 w-4 text-red-600' />
                    <AlertDescription className='text-red-700'>{error}</AlertDescription>
                  </Alert>
                )}

                <Button
                  onClick={handleVerifyCode}
                  disabled={!isCodeComplete || isVerifying}
                  style={{ backgroundColor: '#A233B4' }}
                  className='h-12 w-full text-white hover:opacity-90 disabled:opacity-50'
                >
                  {isVerifying ? 'Проверка...' : 'Продолжить'}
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
                  disabled={isVerifying}
                >
                  Назад ко входу
                </Button>
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  );
};
