import z from 'zod';
import { DmsSchema } from '../validation/formSchema';

export type DmsForm = z.infer<typeof DmsSchema>;
