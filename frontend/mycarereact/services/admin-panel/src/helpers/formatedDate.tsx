export const formatedDate = (date: string) => {
  const dateObject = new Date(date);
  const day = dateObject.getDate();
  const month = (dateObject.getMonth() + 1).toString().padStart(2, '0');
  const year = dateObject.getFullYear();
  return `${day}.${month}.${year}`;
};

export const formatDate = (date: string) => {
  const parts = date.split('-');
  const formattedDate = parts[2] + '.' + parts[1] + '.' + parts[0];
  return formattedDate;
};
