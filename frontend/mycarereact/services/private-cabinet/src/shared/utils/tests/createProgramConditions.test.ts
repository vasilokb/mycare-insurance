import { ICondition } from 'shared/ui';
import { createProgramConditions } from '../createProgramConditions';

describe('createProgramConditions', () => {
  it('объект program имеет свойства, идентичные значениям в list', () => {
    const list = { option1: 'Option 1', option2: 'Option 2' };
    const programm = { option1: true, option2: false, option3: true };

    const result: ICondition[] = createProgramConditions(list, programm);

    expect(result).toEqual([
      { condition: true, label: 'Option 1: ' },
      { condition: false, label: 'Option 2: ' },
    ]);
  });

  it('следует пропустить ключи, которых нет в списке', () => {
    const list = { option1: 'Option 1' };
    const programm = { option2: true };

    const result: ICondition[] = createProgramConditions(list, programm);

    expect(result).toEqual([]);
  });

  it('следует пропустить, если условие не boolean', () => {
    const list = { option1: 'Option 1' };
    const programm = { option1: 1232313 };

    const result: ICondition[] = createProgramConditions(list, programm);

    expect(result).toEqual([]);
  });

  it('возвращает пустой массив, если не выполнено ни одного условия', () => {
    const list = {};
    const programm = {};

    const result: ICondition[] = createProgramConditions(list, programm);

    expect(result).toEqual([]);
  });
});
