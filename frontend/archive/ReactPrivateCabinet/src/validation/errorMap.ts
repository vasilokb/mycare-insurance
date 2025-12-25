import type { ZodErrorMap } from 'zod';

export const ErrorMap: ZodErrorMap = (issue) => {
  const fieldName = issue.path[0];
  switch (fieldName) {
    default: {
      return { message: 'Необходимо к заполнению' };
    }
  }
};

export const DocumentErrorMap: ZodErrorMap = (issue) => {
  const fieldName = issue.path[0];
  switch (fieldName) {
    case 'birthDate': {
      return { message: '' };
    }
    default: {
      return { message: 'oops!' };
    }
  }
};
