import z from 'zod';
import { CommercialSchema } from './CommerciaShema';

export type CommercialForm = z.infer<typeof CommercialSchema>;
