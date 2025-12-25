import type { z } from 'zod';
import type { OptionsSchema } from './pages/TravelForm/components/Options/schema';
import type { TravelFormSchema } from './pages/TravelForm/schema';

export type OptionsForm = z.infer<typeof OptionsSchema>;
export type TravelFormType = z.infer<typeof TravelFormSchema>;
