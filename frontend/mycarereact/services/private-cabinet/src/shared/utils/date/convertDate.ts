export const convertDate = (dateString: string) => {
  return dateString.replace(/-/g, '.');
};

export const parseDate = (dateString: string): Date => {
  const [day, month, year] = dateString.split('.').map(Number);
  return new Date(year + 2000, month - 1, day);
};
