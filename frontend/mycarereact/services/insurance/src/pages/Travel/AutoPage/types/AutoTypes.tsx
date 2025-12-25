import z from 'zod';
import { AutoSchema } from '../validator/AutoSchema';

export type AutoForm = z.infer<typeof AutoSchema>;
