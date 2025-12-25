import z from 'zod';
import { AuthErrorMap } from './errorMap';

// Имя (First Name) validation
export const firstNameSchema = z
  .string({ errorMap: AuthErrorMap })
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите имя.')
  .max(40, 'Имя не может быть длиннее 40 символов')
  .regex(
    /^[А-ЯЁ][а-яё]*([-\s][А-ЯЁ]?[а-яё]+)*$/,
    'Введите корректное имя, используя кириллицу, пробелы и дефисы.'
  )
  .refine((val) => !/\s{2,}/.test(val), {
    message: 'Введите корректное имя, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/-{2,}/.test(val), {
    message: 'Введите корректное имя, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/[\s-][\s-]/.test(val), {
    message: 'Введите корректное имя, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/[a-zA-Z0-9]/.test(val), {
    message: 'Введите корректное имя, используя кириллицу, пробелы и дефисы.',
  });

// Фамилия (Last Name) validation
export const lastNameSchema = z
  .string({ errorMap: AuthErrorMap })
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите фамилию.')
  .max(40, 'Фамилия не может быть длиннее 40 символов')
  .regex(
    /^[А-ЯЁ][а-яё]*([-\s][А-ЯЁ]?[а-яё]+)*$/,
    'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.'
  )
  .refine((val) => !/\s{2,}/.test(val), {
    message: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/-{2,}/.test(val), {
    message: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/[\s-][\s-]/.test(val), {
    message: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => !/[a-zA-Z0-9]/.test(val), {
    message: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  })
  .refine((val) => (val.match(/-/g) || []).length <= 1, {
    message: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  });

// Отчество (Middle Name) validation - optional
export const middleNameSchema = z
  .string()
  .max(40, 'Отчество не может быть длиннее 40 символов')
  .regex(
    /^$|^[А-ЯЁ][а-яё]*([\s][А-ЯЁ]?[а-яё]+)*$/,
    'Введите корректное отчество, используя кириллицу и пробел.'
  )
  .refine((val) => !val || !/\s{2,}/.test(val), {
    message: 'Введите корректное отчество, используя кириллицу и пробел.',
  })
  .refine((val) => !val || !/-{2,}/.test(val), {
    message: 'Введите корректное отчество, используя кириллицу и пробел.',
  })
  .refine((val) => !val || !/[\s-][\s-]/.test(val), {
    message: 'Введите корректное отчество, используя кириллицу и пробел.',
  })
  .refine((val) => !val || !/[a-zA-Z0-9]/.test(val), {
    message: 'Введите корректное отчество, используя кириллицу и пробел.',
  })
  .refine((val) => !val || (val.match(/\s/g) || []).length <= 1, {
    message: 'Введите корректное отчество, используя кириллицу и пробел.',
  })
  .optional()
  .or(z.literal(''));

// Дата рождения (Birth Date) validation
export const birthDateSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите значение.')
  .refine(
    (val) => {
      if (!val) return false;
      const date = new Date(val);
      const minDate = new Date('1910-01-01');
      return date >= minDate;
    },
    {
      message: 'Введите или выберите корректную дату рождения.',
    }
  )
  .refine(
    (val) => {
      if (!val) return false;
      const date = new Date(val);
      const today = new Date();
      const age = today.getFullYear() - date.getFullYear();
      const monthDiff = today.getMonth() - date.getMonth();
      const dayDiff = today.getDate() - date.getDate();

      // Check if user is at least 18 years old
      if (age > 18) return true;
      if (age === 18) {
        if (monthDiff > 0) return true;
        if (monthDiff === 0 && dayDiff >= 0) return true;
      }
      return false;
    },
    {
      message: 'Введите или выберите корректную дату рождения.',
    }
  );

// Дата рождения для страхуемого лица (без ограничения по возрасту)
export const insuredPersonBirthDateSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите значение.')
  .refine(
    (val) => {
      if (!val) return false;
      const date = new Date(val);
      const minDate = new Date('1910-01-01');
      const today = new Date();
      return date >= minDate && date <= today;
    },
    {
      message: 'Введите или выберите корректную дату рождения.',
    }
  );

// Пол (Gender) validation
export const genderSchema = z.enum(['MALE', 'FEMALE'], {
  errorMap: () => ({ message: 'Поле обязательно для заполнения. Пожалуйста, выберите значение.' }),
});

// Complete personal info schema
export const personalInfoSchema = z.object({
  firstName: firstNameSchema,
  lastName: lastNameSchema,
  middleName: middleNameSchema,
  birthDate: birthDateSchema,
  gender: genderSchema,
});

// Schema for insured person (no age restriction)
export const insuredPersonalInfoSchema = z.object({
  firstName: firstNameSchema,
  lastName: lastNameSchema,
  middleName: middleNameSchema,
  birthDate: insuredPersonBirthDateSchema,
  gender: genderSchema,
});
