import z from 'zod';
import { ConstructionInstallationSchema } from 'entities/ciw/lib/validation/ConstructionInstallationSchema';

export type ConstructionForm = z.infer<typeof ConstructionInstallationSchema>;
