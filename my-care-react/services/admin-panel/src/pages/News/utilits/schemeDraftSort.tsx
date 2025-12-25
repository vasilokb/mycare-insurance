import { z } from 'zod';
import { defaultValidationSchema } from '../components/Drafts/schemeDraft';

export const schemeDraftSort = z.object({
  dataStart: defaultValidationSchema,
  dataEnd: defaultValidationSchema,
});
