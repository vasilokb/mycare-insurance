import { ICondition } from '../../shared/ui';

export const createProgramConditions = (list: object, programm: object): ICondition[] => {
  const conditions: ICondition[] = [];

  for (const k in programm) {
    if (Object.prototype.hasOwnProperty.call(programm, k)) {
      const key = k as keyof typeof programm;
      const itemInList: string | undefined = list[key];
      if (!itemInList) continue;

      const condition = programm[key];
      if (typeof condition === 'boolean') {
        conditions.push({ condition, label: itemInList + ': ' });
      }
    }
  }
  return conditions;
};
