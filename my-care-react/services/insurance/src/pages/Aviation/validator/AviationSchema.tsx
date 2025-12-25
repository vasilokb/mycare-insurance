import { schemeStepOneAviation } from '../Form/StepOneAviation/schemeStepOneAviation';
import { schemeStepThreeAviation } from '../Form/StepThreeAviation/schemeStepThreeAviation';
import { schemeStepTwoAviation } from '../Form/StepTwoAviation/schemeStepTwoAviation';

export const AviationScheme = schemeStepOneAviation
  .merge(schemeStepTwoAviation)
  .merge(schemeStepThreeAviation);
