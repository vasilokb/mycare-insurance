// TODO перенести в shared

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
  const currentDate = new Date(date);
  if (Number.isFinite(years) && currentDate instanceof Date) {
    const thisYear = currentDate.getFullYear();
    currentDate.setFullYear(thisYear + years);
    return currentDate;
  }
  throw new Error('incorrect param in function getDateNYearsAfterDate');
};

export const getDateNDaysAfterDate = (date: Date, days: number) => {
  const currentDate = new Date(date);
  if (Number.isFinite(days) && days > 0 && currentDate instanceof Date) {
    const thisDate = currentDate.getDate();
    currentDate.setDate(thisDate + days);
    return currentDate;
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
