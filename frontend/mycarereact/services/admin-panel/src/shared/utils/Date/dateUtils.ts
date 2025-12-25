export const getAdultDate = () => {
  const date = new Date();
  const thisYear = new Date().getFullYear();
  date.setFullYear(thisYear - 18);

  return date;
};

export const getNYearsAgoDate = (years: number) => {
  if (Number.isFinite(years) && years > 0) {
    const date = new Date();
    const thisYear = new Date().getFullYear();
    date.setFullYear(thisYear - years);
    return date;
  }
  throw new Error('incorrect param in function getNYearsAgoDate');
};

export const getDateNYearsAfterDate = (date: Date, years: number) => {
  if (Number.isFinite(years) && years > 0 && date instanceof Date) {
    const thisYear = date.getFullYear();
    date.setFullYear(thisYear + years);
    return date;
  }
  throw new Error('incorrect param in function getDateNYearsAfterDate');
};

export const getDateNDaysAfterDate = (date: Date, days: number) => {
  if (Number.isFinite(days) && days > 0 && date instanceof Date) {
    const thisDate = date.getDate();
    date.setDate(thisDate + days);
    return date;
  }
  throw new Error('incorrect param in function getDateNDaysAfterDate');
};

export const getNMonthAgoDate = (months: number) => {
  if (Number.isFinite(months) && months > 0) {
    const date = new Date();
    const thisMonth = new Date().getMonth();
    date.setMonth(thisMonth - months);
    return date;
  }
  throw new Error('incorrect param in function getNMonthAgoDate');
};

export const getDatePlusOneDay = (date: Date) => {
  const day = new Date(date).getDate();
  const month = new Date(date).getMonth();
  const year = new Date(date).getFullYear();
  return `${year}-${month + 1}-${day + 1}`;
};
