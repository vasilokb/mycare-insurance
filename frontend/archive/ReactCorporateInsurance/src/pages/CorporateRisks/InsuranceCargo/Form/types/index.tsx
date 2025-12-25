import z from 'zod';
import { CargoSchema } from 'pages/CorporateRisks/InsuranceCargo/Form/validation/CargoSchema';

export type CargoForm = z.infer<typeof CargoSchema>;
