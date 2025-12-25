import { OptionsSchema } from './components/Options/schema';
import { ApplicationSchema } from './components/Application/schema';

export const TravelFormSchema = OptionsSchema.merge(ApplicationSchema);
