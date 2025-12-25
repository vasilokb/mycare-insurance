import { schemeStepOneOffice } from '../Form/StepOneOffices/schemeStepOne';
import { schemeStepThreeOffice } from '../Form/StepThreeOffices/schemeStepThree';
import { schemeStepTwoOffice } from '../Form/StepTwoOffices/schemeStepTwo';

export const OfficesScheme = schemeStepOneOffice
  .merge(schemeStepTwoOffice)
  .merge(schemeStepThreeOffice);
