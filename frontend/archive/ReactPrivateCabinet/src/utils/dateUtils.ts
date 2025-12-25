export const parseDate = (rawDateString: string) => {
  const arr = rawDateString.split('.').reverse();
  const localeDateString = arr.join('.');
  return new Date(Date.parse(localeDateString));
};

export const getAdjustedDate = (years: number) => {
  const date = new Date();
  const thisYear = new Date().getFullYear();
  date.setFullYear(thisYear + years);

  return date;
};

const getAge = (DOBLocaleString: string) => {
  const birthDate = parseDate(DOBLocaleString);
  const today = new Date();
  const year = today.getFullYear() - birthDate.getFullYear();
  const month = today.getMonth() - birthDate.getMonth();
  const day = today.getDate() - birthDate.getDate();

  if (month < 0) {
    return year - 1;
  }
  if (month === 0 && day < 0) {
    return year - 1;
  }
  return year;
};

export const isAdult = (DOBLocaleString: string) => getAge(DOBLocaleString) >= 18;

export const checkIssuedDate = (DOBLocaleString: string, issuedLocaleString: string) => {
  const age = getAge(DOBLocaleString);
  const birthDate = parseDate(DOBLocaleString);
  const issuedDate = parseDate(issuedLocaleString);
  const issuedYear = issuedDate.getFullYear() - birthDate.getFullYear();
  if (age < 20 && issuedYear < 14) {
    return false;
  }
  if (age >= 20 && age < 45 && issuedYear < 20) {
    return false;
  }
  if (age >= 45 && issuedYear < 45) {
    return false;
  }
  return true;
};

export const getExpirationDate = (DOBLocaleString: string | undefined): Date => {
  if (typeof DOBLocaleString !== 'string') {
    return new Date('error');
  }
  const age = getAge(DOBLocaleString);
  const birthDate = parseDate(DOBLocaleString);
  const expirationDate = new Date(birthDate);

  if (birthDate.getMonth() + 3 > 12) {
    expirationDate.setFullYear(birthDate.getFullYear() + 1);
  }

  expirationDate.setMonth(birthDate.getMonth() + 3);

  if (age < 20) {
    expirationDate.setFullYear(expirationDate.getFullYear() + 20);
    return expirationDate;
  }
  if (age < 45) {
    expirationDate.setFullYear(expirationDate.getFullYear() + 45);
    return expirationDate;
  }
  expirationDate.setFullYear(expirationDate.getFullYear() + 120);
  return expirationDate;
};
