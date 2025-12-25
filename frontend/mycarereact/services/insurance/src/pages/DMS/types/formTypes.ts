import z from 'zod';
import { DmsSchema } from '../validator/formSchema';

export type DmsForm = z.infer<typeof DmsSchema>;
