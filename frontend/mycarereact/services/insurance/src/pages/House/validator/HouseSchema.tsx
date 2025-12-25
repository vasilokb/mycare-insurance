import { schemeStepOneHouse } from '../Form/StepOneHouse/schemeStepOneHouse';
import { schemeStepTwoHouse } from '../Form/StepTwoHouse/schemeStepTwoHouse';

export const HouseSchema = schemeStepOneHouse.merge(schemeStepTwoHouse);
