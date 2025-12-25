export const getAdultDate = () => {
  const date = new Date();
  const thisYear = new Date().getFullYear();
  date.setFullYear(thisYear - 18);

  return date;
};
