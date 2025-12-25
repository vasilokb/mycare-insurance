import z from 'zod';
import { BuildingSchema } from './BuildingSchema';

export type BuildingForm = z.infer<typeof BuildingSchema>;
