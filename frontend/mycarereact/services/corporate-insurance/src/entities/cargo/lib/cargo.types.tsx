import z from 'zod';
import { CargoSchema } from './validation/CargoSchema';

export type CargoForm = z.infer<typeof CargoSchema>;
