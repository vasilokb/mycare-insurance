export const formatedDate = (date) => {
  const dateObject = new Date(date);
  const day = dateObject.getDate();
  const month = (dateObject.getMonth() + 1).toString().padStart(2, '0');
  const year = dateObject.getFullYear();
  return `${day}.${month}.${year}`;
};
