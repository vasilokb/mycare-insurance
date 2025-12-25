export const getNYearsAgoDate = (years: number) => {
  if (Number.isFinite(years) && years > 0) {
    const date = new Date();
    const thisYear = new Date().getFullYear();
    date.setFullYear(thisYear - years);
    return date;
  }
  throw new Error('incorrect param in function getNYearsAgoDate');
};

export const formatDate = (dateString: string): string => {
  const date = new Date(dateString);
  const day = String(date.getDate()).padStart(2, '0');
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const year = date.getFullYear();
  return `${day}-${month}-${year}`;
};
