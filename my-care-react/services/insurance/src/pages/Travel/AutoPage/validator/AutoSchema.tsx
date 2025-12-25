import { schemeStepOneAuto } from '../Form/StepOneAuto/schemeStepOneAuto';
import { schemeStepTwoAuto } from '../Form/StepTwoAuto/schemeStepTwoAuto';

export const AutoSchema = schemeStepOneAuto.merge(schemeStepTwoAuto);
