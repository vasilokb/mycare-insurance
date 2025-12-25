import { schemeStepOneVacancy } from '../Form/StepOneVacancy/schemeStepOne';
import { schemeStepThreeVacancy } from '../Form/StepThreeVacancy/schemeStepThree';
import { schemeStepTwoVacancy } from '../Form/StepTwoVacancy/schemeStepTwo';

export const VacancyScheme = schemeStepOneVacancy
  .merge(schemeStepTwoVacancy)
  .merge(schemeStepThreeVacancy);
