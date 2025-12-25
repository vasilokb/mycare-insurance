import { useState, useEffect } from 'react';
import { Card, CardContent, Button, Badge } from 'ui';
import { Users, Building2, User } from 'lucide-react';
import authService from '../api/authService';
import { BaseUser, UserType } from '../types/api';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/30c73effa435869acb30c08834421fc541550927.png';

interface RoleSelectionScreenProps {
  onRoleSelect: (role: string) => void;
}

export const RoleSelectionScreen = ({ onRoleSelect }: RoleSelectionScreenProps) => {
  const [user, setUser] = useState<(BaseUser & { role?: string }) | null>(null);

  useEffect(() => {
    const currentUser = authService.getCurrentUser<BaseUser & { role?: string }>();
    setUser(currentUser);
  }, []);

  const getRolesForUserType = (userType?: UserType): typeof roles => {
    if (userType === UserType.EMPLOYEE || userType === UserType.MODERATOR) {
      return roles;
    }
    return [];
  };

  const roles = [
    {
      id: 'insurance_specialist_ic',
      title: 'Специалист СК по работе с физ. лицами',
      description: 'Управление заявками, полисами и клиентами - физическими лицами',
      icon: Users,
      color: 'from-blue-500 to-blue-600',
      available: true,
    },
    {
      id: 'insurance_specialist_cc',
      title: 'Специалист СК по работе с юр. лицами',
      description: 'Управление заявками, полисами и клиентами - юридическими лицами',
      icon: Building2,
      color: 'from-purple-500 to-purple-600',
      available: true,
    },
    {
      id: 'insurance_claim_specialist_ic',
      title: 'Специалист СК по работе с выплатами физ. лиц',
      description: 'Обработка страховых выплат для физических лиц',
      icon: User,
      color: 'from-green-500 to-green-600',
      available: false,
    },
    {
      id: 'insurance_claim_specialist_cc',
      title: 'Специалист СК по работе с выплатами юр. лиц',
      description: 'Обработка страховых выплат для юридических лиц',
      icon: Building2,
      color: 'from-orange-500 to-orange-600',
      available: false,
    },
    {
      id: 'insurance_manager',
      title: 'Главный менеджер',
      description: 'Руководитель специалистов страховой компании',
      icon: User,
      color: 'from-red-500 to-red-600',
      available: false,
    },
  ];

  return (
    <div
      className='flex min-h-screen flex-1 items-center justify-center p-6'
      style={{
        backgroundImage: `url(${backgroundImage})`,
        backgroundSize: 'cover',
        backgroundPosition: 'center',
        backgroundRepeat: 'no-repeat',
        fontFamily: 'Montserrat, sans-serif',
      }}
    >
      <div className='mx-auto w-full max-w-6xl'>
        <div className='mb-12 text-center'>
          <div className='mb-6 flex items-center justify-center'>
            <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
          </div>

          <h2 className='mb-4 text-2xl text-gray-800'>Выберите роль специалиста</h2>
          <p className='mx-auto max-w-2xl text-gray-600'>
            Для продолжения работы с системой выберите соответствующую роль специалиста. Каждая роль
            предоставляет доступ к определенному функционалу системы.
          </p>
        </div>

        <div className='grid grid-cols-1 justify-center gap-6 md:grid-cols-2 lg:grid-cols-3'>
          {getRolesForUserType(user?.userType).map((role) => {
            const IconComponent = role.icon;
            return (
              <Card
                key={role.id}
                className={`group border-0 bg-white/80 shadow-lg backdrop-blur-sm transition-all duration-200 hover:shadow-xl ${
                  role.available ? 'cursor-pointer' : 'opacity-60'
                }`}
                onClick={() => role.available && onRoleSelect(role.id)}
              >
                <CardContent className='p-6'>
                  <div className='flex h-full flex-col'>
                    <div className='mb-4 flex items-start justify-between'>
                      <div
                        className={`h-12 w-12 bg-gradient-to-r ${role.color} flex items-center justify-center rounded-lg ${
                          role.available ? 'group-hover:scale-110' : ''
                        } transition-transform duration-200`}
                      >
                        <IconComponent className='h-6 w-6 text-white' />
                      </div>
                      <Badge
                        variant={role.available ? 'default' : 'secondary'}
                        className={`${
                          role.available
                            ? 'border-green-200 bg-green-100 text-green-700'
                            : 'border-gray-200 bg-gray-100 text-gray-500'
                        }`}
                      >
                        {role.available ? 'Доступно' : 'В разработке'}
                      </Badge>
                    </div>

                    <div className='flex-1 space-y-3'>
                      <h3 className='font-medium leading-snug text-gray-800'>{role.title}</h3>

                      <p className='text-sm leading-relaxed text-gray-600'>{role.description}</p>
                    </div>

                    <div className='mt-6'>
                      <Button
                        className={`w-full ${
                          role.available
                            ? 'text-white shadow-md hover:opacity-90 hover:shadow-lg'
                            : 'cursor-not-allowed bg-gray-100 text-gray-400'
                        } transition-all duration-200`}
                        style={role.available ? { backgroundColor: '#A233B4' } : {}}
                        disabled={!role.available}
                        onClick={(e) => {
                          e.stopPropagation();
                          if (role.available) onRoleSelect(role.id);
                        }}
                      >
                        {role.available ? 'Выбрать роль' : 'Недоступно'}
                      </Button>
                    </div>
                  </div>
                </CardContent>
              </Card>
            );
          })}
        </div>

        <div className='mt-12 text-center text-sm text-gray-500'>
          <p>Если у вас возникли вопросы по выбору роли, обратитесь к администратору системы</p>
        </div>
      </div>
    </div>
  );
};
