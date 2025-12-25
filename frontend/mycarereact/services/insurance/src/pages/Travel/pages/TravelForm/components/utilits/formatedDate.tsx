export const FormaterDate = (date: Date | string) => {
  const dateObject = new Date(date);
  const day = dateObject.getDate();
  const day1 = String(dateObject.getDate()).length === 1 ? `0${day}` : day;
  const month = (dateObject.getMonth() + 1).toString().padStart(2, '0');
  const year = dateObject.getFullYear();
  return `${day1}-${month}-${year}`;
};

export const FormaterDateDMS = (date: string) => {
  const dateObject = new Date(date);
  const day = dateObject.getDate().toString().padStart(2, '0');
  const month = (dateObject.getMonth() + 1).toString().padStart(2, '0');
  const year = dateObject.getFullYear();

  return `${year}-${month}-${day}`;
};
