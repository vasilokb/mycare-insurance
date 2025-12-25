import z from 'zod';
import { CargoSchema } from 'entities/cargo/lib/validation/CargoSchema';

export type CargoForm = z.infer<typeof CargoSchema>;
