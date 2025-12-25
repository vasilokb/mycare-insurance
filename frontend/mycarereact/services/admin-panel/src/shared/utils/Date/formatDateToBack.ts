export const formatDateToBackend = (dateInput: Date | string): string => {
  if (dateInput === undefined || dateInput === null || dateInput === '') {
    return '';
  }
  let dateObj: Date;
  if (dateInput instanceof Date) {
    dateObj = dateInput;
  } else if (typeof dateInput === 'string' || typeof dateInput === 'number') {
    dateObj = new Date(dateInput);
  } else {
    console.error(
      'formatDateToBackend received unexpected type for dateInput:',
      typeof dateInput,
      dateInput
    );
    return '';
  }
  if (isNaN(dateObj.getTime())) {
    console.error('formatDateToBackend: Invalid Date object created from input:', dateInput);
    return '';
  }
  const year = dateObj.getFullYear();
  const month = String(dateObj.getMonth() + 1).padStart(2, '0');
  const day = String(dateObj.getDate()).padStart(2, '0');
  return `${day}-${month}-${year}`;
};
