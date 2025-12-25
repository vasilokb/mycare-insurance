import React, { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '../ui/card';
import { Button } from '../ui/button';
import { Input } from '../ui/input';
import { Label } from '../ui/label';
import { Alert, AlertDescription } from '../ui/alert';
import { Eye, EyeOff, CheckCircle, AlertCircle, Check, X } from 'lucide-react';
import { Progress } from '../ui/progress';
import logoImage from '../assets/37144d4b04cb6fa2753776d9d74ad9d58f25a3b0.png';
import backgroundImage from '../assets/d1f289665efe8861d556e1ff8bc0017ff05d0780.png';

interface RegistrationScreenProps {
  onComplete: (formData: RegistrationFormData) => void;
  onBack: () => void;
}

interface RegistrationFormData {
  email: string;
  password: string;
  confirmPassword: string;
  firstName: string;
  lastName: string;
  middleName: string;

  birthDate: string;
  phone: string;

  passportSeries: string;
  passportNumber: string;
  passportIssueDate: string;
  passportDepartmentCode: string;
  passportIssuedBy: string;

  registrationAddress: string;
  residenceAddressSame: boolean;
  residenceAddress: string;
}

interface ValidationErrors {
  [key: string]: string;
}

interface PasswordStrength {
  score: number;
  label: string;
  color: string;
}

export const RegistrationScreen = ({ onComplete, onBack }: RegistrationScreenProps) => {
  const [currentStep, setCurrentStep] = useState(1);
  const [showPassword, setShowPassword] = useState(false);
  const [showConfirmPassword, setShowConfirmPassword] = useState(false);
  const [errors, setErrors] = useState<ValidationErrors>({});
  const [touchedFields, setTouchedFields] = useState<Record<string, boolean>>({});

  const [formData, setFormData] = useState<RegistrationFormData>({
    email: '',
    password: '',
    confirmPassword: '',
    firstName: '',
    lastName: '',
    middleName: '',
    birthDate: '',
    phone: '',
    passportSeries: '',
    passportNumber: '',
    passportIssueDate: '',
    passportDepartmentCode: '',
    passportIssuedBy: '',
    registrationAddress: '',
    residenceAddressSame: true,
    residenceAddress: '',
  });

  const validateEmail = (email: string): string | undefined => {
    if (!email) return 'Email обязателен для заполнения';

    const emailRegex = /^[a-zA-Z0-9._~-]+@[a-zA-Z0-9.]+\.[a-zA-Z]{2,}$/;
    if (!emailRegex.test(email)) {
      return 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
    }

    return undefined;
  };

  const getPasswordStrength = (password: string): PasswordStrength => {
    if (!password) return { score: 0, label: '', color: 'bg-gray-200' };

    let score = 0;

    if (password.length >= 8) score++;
    if (password.length >= 12) score++;

    if (/[a-z]/.test(password)) score++;
    if (/[A-Z]/.test(password)) score++;
    if (/\d/.test(password)) score++;
    if (/[#?!@$%^&*_-]/.test(password)) score++;

    if (score <= 2) return { score, label: 'Слабый', color: 'bg-red-500' };
    if (score <= 4) return { score, label: 'Средний', color: 'bg-yellow-500' };
    return { score, label: 'Сильный', color: 'bg-green-500' };
  };

  const validatePassword = (password: string): string | undefined => {
    if (!password) return 'Пароль обязателен для заполнения';

    if (password.length < 8 || password.length > 20) {
      return 'Пароль должен содержать от 8 до 20 символов';
    }

    const forbiddenRegex = /[\s\u0400-\u04FF\t\n\r]/;
    if (forbiddenRegex.test(password)) {
      return 'Пароль не должен содержать пробелы и кириллицу';
    }

    const validRegex = /^[a-zA-Z0-9#?!@$%^&*_-]+$/;
    if (!validRegex.test(password)) {
      return 'Допустимы только латинские буквы, цифры и спецсимволы (#?!@$%^&*-_)';
    }

    const hasDigit = /\d/.test(password);
    const hasLowercase = /[a-z]/.test(password);
    const hasUppercase = /[A-Z]/.test(password);
    const hasSpecialChar = /[#?!@$%^&*_-]/.test(password);

    if (!hasDigit) return 'Пароль должен содержать хотя бы одну цифру';
    if (!hasLowercase) return 'Пароль должен содержать строчные буквы';
    if (!hasUppercase) return 'Пароль должен содержать заглавные буквы';
    if (!hasSpecialChar) return 'Пароль должен содержать спецсимвол (#?!@$%^&*-_)';

    return undefined;
  };

  const validateConfirmPassword = (
    confirmPassword: string,
    password: string
  ): string | undefined => {
    if (!confirmPassword) return 'Подтверждение пароля обязательно';
    if (confirmPassword !== password) return 'Пароли не совпадают';
    return undefined;
  };

  const validateName = (name: string, fieldName: string): string | undefined => {
    if (!name) return `${fieldName} обязательно для заполнения`;
    if (name.length < 2) return `${fieldName} должно содержать минимум 2 символа`;
    if (!/^[а-яА-ЯёЁa-zA-Z\s-]+$/.test(name)) {
      return `${fieldName} может содержать только буквы, пробелы и дефисы`;
    }
    return undefined;
  };

  const validateBirthDate = (date: string): string | undefined => {
    if (!date) return 'Дата рождения обязательна для заполнения';

    const dateRegex = /^\d{2}\.\d{2}\.\d{4}$/;
    if (!dateRegex.test(date)) {
      return 'Неверный формат даты. Используйте ДД.ММ.ГГГГ';
    }

    const parts = date.split('.');
    const day = parseInt(parts[0], 10);
    const month = parseInt(parts[1], 10);
    const year = parseInt(parts[2], 10);

    const birthDate = new Date(year, month - 1, day);
    const today = new Date();
    const age = today.getFullYear() - birthDate.getFullYear();

    if (
      age < 18 ||
      (age === 18 &&
        today < new Date(today.getFullYear(), birthDate.getMonth(), birthDate.getDate()))
    ) {
      return 'Вам должно быть не менее 18 лет';
    }

    if (age > 120) {
      return 'Некорректная дата рождения';
    }

    return undefined;
  };

  const validatePhone = (phone: string): string | undefined => {
    if (!phone) return 'Телефон обязателен для заполнения';

    const phoneRegex = /^\+7 \(\d{3}\) \d{3}-\d{2}-\d{2}$/;
    if (!phoneRegex.test(phone)) {
      return 'Неверный формат. Используйте +7 (XXX) XXX-XX-XX';
    }

    return undefined;
  };

  const validatePassportSeries = (series: string): string | undefined => {
    if (!series) return 'Серия паспорта обязательна для заполнения';
    if (!/^\d{4}$/.test(series)) return 'Серия должна содержать 4 цифры';
    return undefined;
  };

  const validatePassportNumber = (number: string): string | undefined => {
    if (!number) return 'Номер паспорта обязателен для заполнения';
    if (!/^\d{6}$/.test(number)) return 'Номер должен содержать 6 цифр';
    return undefined;
  };

  const validatePassportIssueDate = (date: string): string | undefined => {
    if (!date) return 'Дата выдачи обязательна для заполнения';

    const dateRegex = /^\d{2}\.\d{2}\.\d{4}$/;
    if (!dateRegex.test(date)) {
      return 'Неверный формат даты. Используйте ДД.ММ.ГГГГ';
    }

    const parts = date.split('.');
    const day = parseInt(parts[0], 10);
    const month = parseInt(parts[1], 10);
    const year = parseInt(parts[2], 10);

    const issueDate = new Date(year, month - 1, day);
    const today = new Date();

    if (issueDate > today) {
      return 'Дата выдачи не может быть в будущем';
    }

    return undefined;
  };

  const validateDepartmentCode = (code: string): string | undefined => {
    if (!code) return 'Код подразделения обязателен для заполнения';
    if (!/^\d{3}-\d{3}$/.test(code)) {
      return 'Неверный формат. Используйте XXX-XXX';
    }
    return undefined;
  };

  const validateIssuedBy = (text: string): string | undefined => {
    if (!text) return 'Поле "Кем выдан" обязательно для заполнения';
    if (text.length < 10) return 'Слишком короткое значение';
    return undefined;
  };

  const validateAddress = (address: string): string | undefined => {
    if (!address) return 'Адрес обязателен для заполнения';
    if (address.length < 10) return 'Адрес слишком короткий';
    return undefined;
  };

  const formatDateInput = (value: string): string => {
    const digitsOnly = value.replace(/\D/g, '');
    if (digitsOnly.length <= 2) return digitsOnly;
    if (digitsOnly.length <= 4) return `${digitsOnly.slice(0, 2)}.${digitsOnly.slice(2)}`;
    return `${digitsOnly.slice(0, 2)}.${digitsOnly.slice(2, 4)}.${digitsOnly.slice(4, 8)}`;
  };

  const formatPhoneInput = (value: string): string => {
    const digitsOnly = value.replace(/\D/g, '');
    if (digitsOnly.length === 0) return '';
    if (digitsOnly.length <= 1) return `+7 (${digitsOnly}`;
    if (digitsOnly.length <= 4) return `+7 (${digitsOnly.slice(1)}`;
    if (digitsOnly.length <= 7) return `+7 (${digitsOnly.slice(1, 4)}) ${digitsOnly.slice(4)}`;
    if (digitsOnly.length <= 9)
      return `+7 (${digitsOnly.slice(1, 4)}) ${digitsOnly.slice(4, 7)}-${digitsOnly.slice(7)}`;
    return `+7 (${digitsOnly.slice(1, 4)}) ${digitsOnly.slice(4, 7)}-${digitsOnly.slice(7, 9)}-${digitsOnly.slice(9, 11)}`;
  };

  const formatDepartmentCode = (value: string): string => {
    const digitsOnly = value.replace(/\D/g, '');
    if (digitsOnly.length <= 3) return digitsOnly;
    return `${digitsOnly.slice(0, 3)}-${digitsOnly.slice(3, 6)}`;
  };

  const handleFieldChange = (field: keyof RegistrationFormData, value: string | boolean) => {
    setFormData((prev) => ({ ...prev, [field]: value }));

    if (errors[field]) {
      setErrors((prev) => {
        const newErrors = { ...prev };
        delete newErrors[field];
        return newErrors;
      });
    }
  };

  const handleFieldBlur = (field: keyof RegistrationFormData) => {
    setTouchedFields((prev) => ({ ...prev, [field]: true }));

    const value = formData[field];
    let error: string | undefined;

    switch (field) {
      case 'email':
        error = validateEmail(value as string);
        break;
      case 'password':
        error = validatePassword(value as string);
        break;
      case 'confirmPassword':
        error = formData.password !== value ? 'Пароли не совпадают' : undefined;
        break;
      case 'firstName':
        error = validateName(value as string, 'Имя');
        break;
      case 'lastName':
        error = validateName(value as string, 'Фамилия');
        break;
      case 'middleName':
        break;
      case 'birthDate':
        error = validateBirthDate(value as string);
        break;
      case 'phone':
        error = validatePhone(value as string);
        break;
      case 'passportSeries':
        error = validatePassportSeries(value as string);
        break;
      case 'passportNumber':
        error = validatePassportNumber(value as string);
        break;
      case 'passportIssueDate':
        error = validatePassportIssueDate(value as string);
        break;
      case 'passportDepartmentCode':
        error = validateDepartmentCode(value as string);
        break;
      case 'passportIssuedBy':
        error = validateIssuedBy(value as string);
        break;
      case 'registrationAddress':
        error = validateAddress(value as string);
        break;
      case 'residenceAddress':
        if (!formData.residenceAddressSame) {
          error = validateAddress(value as string);
        }
        break;
    }

    if (error) {
      setErrors((prev) => ({ ...prev, [field]: error! }));
    }
  };

  const validateCurrentStep = (): boolean => {
    const newErrors: ValidationErrors = {};

    if (currentStep === 1) {
      const emailError = validateEmail(formData.email);
      if (emailError) newErrors.email = emailError;

      const passwordError = validatePassword(formData.password);
      if (passwordError) newErrors.password = passwordError;

      const confirmPasswordError = validateConfirmPassword(
        formData.confirmPassword,
        formData.password
      );
      if (confirmPasswordError) newErrors.confirmPassword = confirmPasswordError;

      const firstNameError = validateName(formData.firstName, 'Имя');
      if (firstNameError) newErrors.firstName = firstNameError;

      const lastNameError = validateName(formData.lastName, 'Фамилия');
      if (lastNameError) newErrors.lastName = lastNameError;

      if (formData.middleName) {
        const middleNameError = validateName(formData.middleName, 'Отчество');
        if (middleNameError) newErrors.middleName = middleNameError;
      }
    }

    if (currentStep === 2) {
      const birthDateError = validateBirthDate(formData.birthDate);
      if (birthDateError) newErrors.birthDate = birthDateError;

      const phoneError = validatePhone(formData.phone);
      if (phoneError) newErrors.phone = phoneError;
    }

    if (currentStep === 3) {
      const seriesError = validatePassportSeries(formData.passportSeries);
      if (seriesError) newErrors.passportSeries = seriesError;

      const numberError = validatePassportNumber(formData.passportNumber);
      if (numberError) newErrors.passportNumber = numberError;

      const issueDateError = validatePassportIssueDate(formData.passportIssueDate);
      if (issueDateError) newErrors.passportIssueDate = issueDateError;

      const codeError = validateDepartmentCode(formData.passportDepartmentCode);
      if (codeError) newErrors.passportDepartmentCode = codeError;

      const issuedByError = validateIssuedBy(formData.passportIssuedBy);
      if (issuedByError) newErrors.passportIssuedBy = issuedByError;
    }

    if (currentStep === 4) {
      const registrationAddressError = validateAddress(formData.registrationAddress);
      if (registrationAddressError) newErrors.registrationAddress = registrationAddressError;

      if (!formData.residenceAddressSame) {
        const residenceAddressError = validateAddress(formData.residenceAddress);
        if (residenceAddressError) newErrors.residenceAddress = residenceAddressError;
      }
    }

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleNext = () => {
    if (validateCurrentStep()) {
      if (currentStep < 4) {
        setCurrentStep((prev) => prev + 1);
      } else {
        onComplete(formData);
      }
    }
  };

  const handlePrevious = () => {
    if (currentStep > 1) {
      setCurrentStep((prev) => prev - 1);
    } else {
      onBack();
    }
  };

  const renderProgressIndicator = () => {
    const progress = (currentStep / 4) * 100;

    return (
      <div className='mb-8'>
        <div className='mb-2 flex items-center justify-between'>
          <span className='text-sm' style={{ color: '#A233B4' }}>
            Шаг {currentStep} из 4
          </span>
          <span className='text-sm text-gray-600'>
            {currentStep === 1 && 'Основные данные'}
            {currentStep === 2 && 'Личные данные'}
            {currentStep === 3 && 'Паспортные данные'}
            {currentStep === 4 && 'Адресные данные'}
          </span>
        </div>
        <Progress value={progress} className='h-2' />
      </div>
    );
  };

  const renderPasswordStrength = () => {
    if (!formData.password) return null;

    const strength = getPasswordStrength(formData.password);

    return (
      <div className='mt-2'>
        <div className='mb-1 flex gap-1'>
          {[1, 2, 3, 4, 5, 6].map((level) => (
            <div
              key={level}
              className={`h-1 flex-1 rounded ${
                level <= strength.score ? strength.color : 'bg-gray-200'
              }`}
            />
          ))}
        </div>
        <p
          className={`text-sm ${
            strength.score <= 2
              ? 'text-red-600'
              : strength.score <= 4
                ? 'text-yellow-600'
                : 'text-green-600'
          }`}
        >
          Сложность пароля: {strength.label}
        </p>
      </div>
    );
  };

  const renderPasswordRequirements = () => {
    const hasLength = formData.password.length >= 8 && formData.password.length <= 20;
    const hasDigit = /\d/.test(formData.password);
    const hasLowercase = /[a-z]/.test(formData.password);
    const hasUppercase = /[A-Z]/.test(formData.password);
    const hasSpecialChar = /[#?!@$%^&*_-]/.test(formData.password);

    const requirements = [
      { text: 'От 8 до 20 символов', met: hasLength },
      { text: 'Минимум одна цифра', met: hasDigit },
      { text: 'Строчные буквы (a-z)', met: hasLowercase },
      { text: 'Заглавные буквы (A-Z)', met: hasUppercase },
      { text: 'Спецсимвол (#?!@$%^&*-_)', met: hasSpecialChar },
    ];

    return (
      <div className='mt-2 space-y-1'>
        {requirements.map((req, index) => (
          <div key={index} className='flex items-center gap-2'>
            {req.met ? (
              <Check className='h-4 w-4 text-green-600' />
            ) : (
              <X className='h-4 w-4 text-gray-400' />
            )}
            <span className={`text-sm ${req.met ? 'text-green-600' : 'text-gray-600'}`}>
              {req.text}
            </span>
          </div>
        ))}
      </div>
    );
  };

  const renderStep1 = () => (
    <div className='space-y-5'>
      <div className='space-y-3'>
        <Label htmlFor='email'>E-mail (логин) *</Label>
        <Input
          id='email'
          type='email'
          value={formData.email}
          onChange={(e) => handleFieldChange('email', e.target.value)}
          onBlur={() => handleFieldBlur('email')}
          className={`h-12 ${errors.email ? 'border-red-500' : ''}`}
        />
        {errors.email && <p className='text-sm text-red-600'>{errors.email}</p>}
      </div>

      <div className='space-y-3'>
        <Label htmlFor='password'>Пароль *</Label>
        <div className='relative'>
          <Input
            id='password'
            type={showPassword ? 'text' : 'password'}
            value={formData.password}
            onChange={(e) => handleFieldChange('password', e.target.value)}
            onBlur={() => handleFieldBlur('password')}
            className={`h-12 pr-12 ${errors.password ? 'border-red-500' : ''}`}
          />
          <Button
            type='button'
            variant='ghost'
            size='sm'
            className='absolute right-0 top-0 h-12 px-3 hover:bg-transparent'
            onClick={() => setShowPassword(!showPassword)}
          >
            {showPassword ? (
              <EyeOff className='h-4 w-4 text-gray-500' />
            ) : (
              <Eye className='h-4 w-4 text-gray-500' />
            )}
          </Button>
        </div>
        {errors.password && <p className='text-sm text-red-600'>{errors.password}</p>}
        {renderPasswordStrength()}
        {formData.password && renderPasswordRequirements()}
      </div>

      <div className='space-y-3'>
        <Label htmlFor='confirmPassword'>Подтверждение пароля *</Label>
        <div className='relative'>
          <Input
            id='confirmPassword'
            type={showConfirmPassword ? 'text' : 'password'}
            value={formData.confirmPassword}
            onChange={(e) => handleFieldChange('confirmPassword', e.target.value)}
            onBlur={() => handleFieldBlur('confirmPassword')}
            className={`h-12 pr-12 ${errors.confirmPassword ? 'border-red-500' : ''}`}
          />
          <Button
            type='button'
            variant='ghost'
            size='sm'
            className='absolute right-0 top-0 h-12 px-3 hover:bg-transparent'
            onClick={() => setShowConfirmPassword(!showConfirmPassword)}
          >
            {showConfirmPassword ? (
              <EyeOff className='h-4 w-4 text-gray-500' />
            ) : (
              <Eye className='h-4 w-4 text-gray-500' />
            )}
          </Button>
        </div>
        {errors.confirmPassword && <p className='text-sm text-red-600'>{errors.confirmPassword}</p>}
      </div>

      <div className='grid grid-cols-2 gap-4'>
        <div className='space-y-3'>
          <Label htmlFor='lastName'>Фамилия *</Label>
          <Input
            id='lastName'
            value={formData.lastName}
            onChange={(e) => handleFieldChange('lastName', e.target.value)}
            onBlur={() => handleFieldBlur('lastName')}
            className={`h-12 ${errors.lastName ? 'border-red-500' : ''}`}
          />
          {errors.lastName && <p className='text-sm text-red-600'>{errors.lastName}</p>}
        </div>

        <div className='space-y-3'>
          <Label htmlFor='firstName'>Имя *</Label>
          <Input
            id='firstName'
            value={formData.firstName}
            onChange={(e) => handleFieldChange('firstName', e.target.value)}
            onBlur={() => handleFieldBlur('firstName')}
            className={`h-12 ${errors.firstName ? 'border-red-500' : ''}`}
          />
          {errors.firstName && <p className='text-sm text-red-600'>{errors.firstName}</p>}
        </div>
      </div>

      <div className='space-y-3'>
        <Label htmlFor='middleName'>Отчество</Label>
        <Input
          id='middleName'
          value={formData.middleName}
          onChange={(e) => handleFieldChange('middleName', e.target.value)}
          onBlur={() => handleFieldBlur('middleName')}
          className={`h-12 ${errors.middleName ? 'border-red-500' : ''}`}
        />
        {errors.middleName && <p className='text-sm text-red-600'>{errors.middleName}</p>}
      </div>
    </div>
  );

  const renderStep2 = () => (
    <div className='space-y-5'>
      <div className='space-y-3'>
        <Label htmlFor='birthDate'>Дата рождения *</Label>
        <Input
          id='birthDate'
          placeholder='ДД.ММ.ГГГГ'
          value={formData.birthDate}
          onChange={(e) => handleFieldChange('birthDate', formatDateInput(e.target.value))}
          onBlur={() => handleFieldBlur('birthDate')}
          className={`h-12 ${errors.birthDate ? 'border-red-500' : ''}`}
          maxLength={10}
        />
        {errors.birthDate && <p className='text-sm text-red-600'>{errors.birthDate}</p>}
        <p className='text-sm text-gray-600'>Вам должно быть не менее 18 лет</p>
      </div>

      <div className='space-y-3'>
        <Label htmlFor='phone'>Телефон *</Label>
        <Input
          id='phone'
          placeholder='+7 (___) ___-__-__'
          value={formData.phone}
          onChange={(e) => handleFieldChange('phone', formatPhoneInput(e.target.value))}
          className={`h-12 ${errors.phone ? 'border-red-500' : ''}`}
        />
        {errors.phone && <p className='text-sm text-red-600'>{errors.phone}</p>}
      </div>
    </div>
  );

  const renderStep3 = () => (
    <div className='space-y-5'>
      <div className='grid grid-cols-2 gap-4'>
        <div className='space-y-3'>
          <Label htmlFor='passportSeries'>Серия паспорта *</Label>
          <Input
            id='passportSeries'
            placeholder='0000'
            value={formData.passportSeries}
            onChange={(e) => {
              const value = e.target.value.replace(/\D/g, '').slice(0, 4);
              handleFieldChange('passportSeries', value);
            }}
            onBlur={() => handleFieldBlur('passportSeries')}
            className={`h-12 ${errors.passportSeries ? 'border-red-500' : ''}`}
            maxLength={4}
          />
          {errors.passportSeries && <p className='text-sm text-red-600'>{errors.passportSeries}</p>}
        </div>

        <div className='space-y-3'>
          <Label htmlFor='passportNumber'>Номер паспорта *</Label>
          <Input
            id='passportNumber'
            placeholder='000000'
            value={formData.passportNumber}
            onChange={(e) => {
              const value = e.target.value.replace(/\D/g, '').slice(0, 6);
              handleFieldChange('passportNumber', value);
            }}
            onBlur={() => handleFieldBlur('passportNumber')}
            className={`h-12 ${errors.passportNumber ? 'border-red-500' : ''}`}
            maxLength={6}
          />
          {errors.passportNumber && <p className='text-sm text-red-600'>{errors.passportNumber}</p>}
        </div>
      </div>

      <div className='space-y-3'>
        <Label htmlFor='passportIssueDate'>Дата выдачи *</Label>
        <Input
          id='passportIssueDate'
          placeholder='ДД.ММ.ГГГГ'
          value={formData.passportIssueDate}
          onChange={(e) => handleFieldChange('passportIssueDate', formatDateInput(e.target.value))}
          onBlur={() => handleFieldBlur('passportIssueDate')}
          className={`h-12 ${errors.passportIssueDate ? 'border-red-500' : ''}`}
          maxLength={10}
        />
        {errors.passportIssueDate && (
          <p className='text-sm text-red-600'>{errors.passportIssueDate}</p>
        )}
      </div>

      <div className='space-y-3'>
        <Label htmlFor='passportDepartmentCode'>Код подразделения *</Label>
        <Input
          id='passportDepartmentCode'
          placeholder='000-000'
          value={formData.passportDepartmentCode}
          onChange={(e) =>
            handleFieldChange('passportDepartmentCode', formatDepartmentCode(e.target.value))
          }
          onBlur={() => handleFieldBlur('passportDepartmentCode')}
          className={`h-12 ${errors.passportDepartmentCode ? 'border-red-500' : ''}`}
          maxLength={7}
        />
        {errors.passportDepartmentCode && (
          <p className='text-sm text-red-600'>{errors.passportDepartmentCode}</p>
        )}
      </div>

      <div className='space-y-3'>
        <Label htmlFor='passportIssuedBy'>Кем выдан *</Label>
        <Input
          id='passportIssuedBy'
          value={formData.passportIssuedBy}
          onChange={(e) => handleFieldChange('passportIssuedBy', e.target.value)}
          onBlur={() => handleFieldBlur('passportIssuedBy')}
          className={`h-12 ${errors.passportIssuedBy ? 'border-red-500' : ''}`}
        />
        {errors.passportIssuedBy && (
          <p className='text-sm text-red-600'>{errors.passportIssuedBy}</p>
        )}
      </div>
    </div>
  );

  const renderStep4 = () => (
    <div className='space-y-5'>
      <div className='space-y-3'>
        <Label htmlFor='registrationAddress'>Адрес регистрации *</Label>
        <Input
          id='registrationAddress'
          placeholder='Введите адрес регистрации'
          value={formData.registrationAddress}
          onChange={(e) => handleFieldChange('registrationAddress', e.target.value)}
          onBlur={() => handleFieldBlur('registrationAddress')}
          className={`h-12 ${errors.registrationAddress ? 'border-red-500' : ''}`}
        />
        {errors.registrationAddress && (
          <p className='text-sm text-red-600'>{errors.registrationAddress}</p>
        )}
      </div>

      <div className='flex items-center gap-2'>
        <input
          type='checkbox'
          id='residenceAddressSame'
          checked={formData.residenceAddressSame}
          onChange={(e) => handleFieldChange('residenceAddressSame', e.target.checked)}
          className='h-4 w-4'
        />
        <Label htmlFor='residenceAddressSame' className='cursor-pointer'>
          Адрес проживания совпадает с адресом регистрации
        </Label>
      </div>

      {!formData.residenceAddressSame && (
        <div className='space-y-3'>
          <Label htmlFor='residenceAddress'>Адрес проживания *</Label>
          <Input
            id='residenceAddress'
            placeholder='Введите адрес проживания'
            value={formData.residenceAddress}
            onChange={(e) => handleFieldChange('residenceAddress', e.target.value)}
            onBlur={() => handleFieldBlur('residenceAddress')}
            className={`h-12 ${errors.residenceAddress ? 'border-red-500' : ''}`}
          />
          {errors.residenceAddress && (
            <p className='text-sm text-red-600'>{errors.residenceAddress}</p>
          )}
        </div>
      )}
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
      {/* Белый overlay для осветления фона */}
      <div className='absolute inset-0' style={{ backgroundColor: 'rgba(255, 255, 255, 0.6)' }} />

      <div className='relative z-10 mx-auto w-full max-w-3xl'>
        {/* Логотип */}
        <div className='mb-8 flex items-center justify-center'>
          <img src={logoImage} alt='MyCare' className='h-16 w-auto' />
        </div>

        {/* Форма регистрации */}
        <Card className='w-full' style={{ fontFamily: 'Montserrat, sans-serif' }}>
          <CardHeader className='pb-4 text-center'>
            <CardTitle className='text-3xl'>Регистрация</CardTitle>
          </CardHeader>
          <CardContent className='px-12 pb-8'>
            {renderProgressIndicator()}

            <div className='mb-6'>
              {currentStep === 1 && renderStep1()}
              {currentStep === 2 && renderStep2()}
              {currentStep === 3 && renderStep3()}
              {currentStep === 4 && renderStep4()}
            </div>

            {/* Кнопки навигации */}
            <div className='flex gap-4'>
              <Button
                type='button'
                variant='outline'
                onClick={handlePrevious}
                style={{ borderColor: '#A233B4', color: '#A233B4' }}
                className='h-12 flex-1 hover:bg-gray-50'
              >
                Назад
              </Button>

              <Button
                type='button'
                onClick={handleNext}
                style={{ backgroundColor: '#A233B4' }}
                className='h-12 flex-1 text-white hover:opacity-90'
              >
                {currentStep === 4 ? 'Завершить регистрацию' : 'Далее'}
              </Button>
            </div>

            {/* Ссылка на вход */}
            <div className='mt-6 text-center'>
              <Button
                type='button'
                variant='link'
                onClick={onBack}
                style={{ color: '#A233B4' }}
                className='hover:underline'
              >
                Уже есть аккаунт? Войти
              </Button>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
};

