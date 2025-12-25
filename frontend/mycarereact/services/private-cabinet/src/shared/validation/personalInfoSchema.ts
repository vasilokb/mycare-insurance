import z from 'zod';

// Имя (First Name) validation
export const firstNameSchema = z
  .string()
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
  .string()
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

// Пол (Gender) validation
export const genderSchema = z.enum(['MALE', 'FEMALE'], {
  errorMap: () => ({ message: 'Поле обязательно для заполнения. Пожалуйста, выберите значение.' }),
});

// Название отдела (Department) validation
export const departmentSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите название.')
  .max(255, 'Название отдела не может быть длиннее 255 символов')
  .regex(
    /^[а-яА-ЯёЁa-zA-Z0-9\s\-'"]+$/,
    'Введите корректное название отдела, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.'
  )
  .refine((val) => !/[!#$%&()*+,./:;<=>?@[\]^_`{|}~()]/.test(val), {
    message:
      'Введите корректное название отдела, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.',
  });

// Должность (Position) validation
export const positionSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите должность.')
  .max(200, 'Должность не может быть длиннее 200 символов')
  .regex(
    /^[а-яА-ЯёЁa-zA-Z0-9\s\-'"]+$/,
    'Введите корректную должность сотрудника, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.'
  )
  .refine((val) => !/[!#$%&()*+,./:;<=>?@[\]^_`{|}~()]/.test(val), {
    message:
      'Введите корректную должность сотрудника, используя кириллицу, латиницу, пробелы, дефисы, апостроф и кавычки.',
  });

// Режим работы (Work Mode) validation
export const workModeSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, выберите режим работы.');
