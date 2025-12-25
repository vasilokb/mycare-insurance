import z from 'zod';
import { ConstructionInstallationSchema } from 'pages/CorporateRisks/ConstructionInstallationWorks/Form/validation/ConstructionInstallationSchema';

export type ConstructionForm = z.infer<typeof ConstructionInstallationSchema>;
