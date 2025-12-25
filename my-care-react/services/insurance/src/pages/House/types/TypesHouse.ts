import z from 'zod';
import { HouseSchema } from '../validator/HouseSchema';

export type HouseForm = z.infer<typeof HouseSchema>;
