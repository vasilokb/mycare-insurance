import React from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '../ui/card';
import { Button } from '../ui/button';
import { Mail, CheckCircle } from 'lucide-react';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/d1f289665efe8861d556e1ff8bc0017ff05d0780.png';

interface EmailConfirmationScreenProps {
  email: string;
  onConfirm: () => void;
}

export const EmailConfirmationScreen = ({ email, onConfirm }: EmailConfirmationScreenProps) => {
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
      {/* Белый overlay для осветления фона */}
      <div className='absolute inset-0' style={{ backgroundColor: 'rgba(255, 255, 255, 0.6)' }} />

      <div className='relative z-10 mx-auto w-full max-w-2xl'>
        {/* Логотип */}
        <div className='mb-8 flex items-center justify-center'>
          <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
        </div>

        {/* Карточка подтверждения */}
        <Card className='w-full' style={{ fontFamily: 'Montserrat, sans-serif' }}>
          <CardHeader className='pb-4 pt-8 text-center'>
            {/* Иконка письма */}
            <div className='mb-6 flex justify-center'>
              <div
                className='flex h-20 w-20 items-center justify-center rounded-full'
                style={{ backgroundColor: '#F3E8F7' }}
              >
                <Mail className='h-10 w-10' style={{ color: '#A233B4' }} />
              </div>
            </div>

            <CardTitle className='mb-2 text-3xl'>Подтвердите email</CardTitle>
            <p className='text-gray-600'>Ваш профиль создан, но требуется подтверждение</p>
          </CardHeader>

          <CardContent className='px-12 pb-10'>
            <div className='space-y-5'>
              {/* Информация о письме */}
              <div className='rounded-lg border border-gray-200 bg-gray-50 p-6'>
                <div className='flex items-start gap-3'>
                  <CheckCircle className='mt-0.5 h-5 w-5 flex-shrink-0 text-green-600' />
                  <div>
                    <p className='text-sm'>
                      Письмо с ссылкой для подтверждения отправлено на адрес:
                    </p>
                    <p className='mt-2 font-semibold' style={{ color: '#A233B4' }}>
                      {email}
                    </p>
                  </div>
                </div>
              </div>

              {/* Инструкции */}
              <div className='space-y-4'>
                <div>
                  <h4 className='mb-2'>Что дальше?</h4>
                  <ol className='list-inside list-decimal space-y-2 text-sm text-gray-700'>
                    <li>Проверьте почтовый ящик (также проверьте папку "Спам")</li>
                    <li>Откройте письмо от My Care</li>
                    <li>Перейдите по ссылке подтверждения</li>
                    <li>Ссылка действительна в течение 24 часов</li>
                  </ol>
                </div>

                <div className='rounded-lg border border-blue-200 bg-blue-50 p-4'>
                  <p className='text-sm text-blue-900'>
                    <strong>Важно:</strong> После подтверждения email вам необходимо будет
                    подключить двухфакторную аутентификацию (2FA) для доступа к личному кабинету.
                  </p>
                </div>
              </div>

              {/* Кнопка симуляции подтверждения (для прототипа) */}
              <div className='pt-4'>
                <Button
                  onClick={onConfirm}
                  style={{ backgroundColor: '#A233B4' }}
                  className='h-12 w-full text-white hover:opacity-90'
                >
                  Перейти к подключению 2FA
                </Button>
                <p className='mt-2 text-center text-xs text-gray-500'>
                  (В реальном приложении переход произойдёт после клика по ссылке в письме)
                </p>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
};
