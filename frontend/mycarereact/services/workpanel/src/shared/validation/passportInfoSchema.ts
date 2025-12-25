import z from 'zod';

// Серия паспорта validation (4 цифры)
export const passportSeriesSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите серию паспорта.')
  .regex(/^[0-9]{4}$/, 'Введите корректную серию паспорта (4 цифры).');

// Номер паспорта validation (6 цифр)
export const passportNumberSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите номер паспорта.')
  .regex(/^[0-9]{6}$/, 'Введите корректный номер паспорта (6 цифр).');

// Код подразделения validation (6 цифр, формат ___-___)
export const departmentCodeSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите код подразделения.')
  .regex(/^[0-9]{3}-[0-9]{3}$/, 'Введите корректный код подразделения (формат: 123-456).');

// Кем выдан validation
export const issuedBySchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите кем выдан паспорт.')
  .max(100, 'Поле не может быть длиннее 100 символов')
  .regex(
    /^[А-ЯЁа-яё0-9\s\-.,№"«»]+$/,
    'Введите корректные данные, используя кириллицу, цифры, пробелы и допустимые символы.'
  )
  .refine((val) => !/\s{2,}/.test(val), {
    message: 'Введите корректные данные, используя кириллицу, цифры, пробелы и допустимые символы.',
  });

// Дата выдачи validation (с 1991 года)
export const issueDateSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите дату выдачи.')
  .refine(
    (val) => {
      if (!val) return false;
      const date = new Date(val);
      const minDate = new Date('1991-01-01');
      const today = new Date();
      return date >= minDate && date <= today;
    },
    {
      message:
        'Введите или выберите корректную дату выдачи (с 1991 года, не позднее сегодняшнего дня).',
    }
  );

// ИНН validation (10 или 12 цифр)
export const innSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите ИНН.')
  .regex(/^([0-9]{10}|[0-9]{12})$/, 'Введите корректный ИНН (10 или 12 цифр).');

// СНИЛС validation (11 цифр, формат ___-___-___ __)
export const snilsSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите СНИЛС.')
  .regex(
    /^[0-9]{3}-[0-9]{3}-[0-9]{3}\s[0-9]{2}$/,
    'Введите корректный СНИЛС (формат: 123-456-789 00).'
  );

// Complete passport info schema
export const passportInfoSchema = z.object({
  passportSeries: passportSeriesSchema,
  passportNumber: passportNumberSchema,
  departmentCode: departmentCodeSchema,
  issuedBy: issuedBySchema,
  issueDate: issueDateSchema,
  inn: innSchema,
  snils: snilsSchema,
});
