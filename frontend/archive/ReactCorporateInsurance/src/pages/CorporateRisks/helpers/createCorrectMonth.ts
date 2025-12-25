const titles = ['месяц', 'месяца', 'месяцев'];

export const createCorrectMonth = (num: number) => {
  const cases = [2, 0, 1, 1, 1, 2];

  const lastTwoDigitsFromParam = num % 100;
  const lastDigitFromParam = num % 10;

  const isTeenNumber = lastTwoDigitsFromParam > 4 && lastTwoDigitsFromParam < 20;
  const caseIndexForLastDigit = lastDigitFromParam < 5 ? lastDigitFromParam : 5;

  const selectedCaseIndex = isTeenNumber ? 2 : cases[caseIndexForLastDigit];

  return `${titles[selectedCaseIndex]}`;
};
