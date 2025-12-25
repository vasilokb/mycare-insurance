import { isValid } from 'date-fns';

type TDate = string | Date | number;
type TDateType = 'year' | 'day' | 'month';

class DateUtils {
  parseDate<R = Date>(date: TDate = new Date(), expect: 'date' | 'string' = 'date'): R {
    const newDate = new Date(date);
    if (expect === 'date') return newDate as R;
    return newDate.toLocaleDateString('ru') as R;
  }

  getAdjustedDate(value: number, type: TDateType = 'year', defaultDate: TDate = new Date()): Date {
    const date = this.parseDate(defaultDate);
    if (!Number.isInteger(value)) return date;

    const variants: Record<TDateType, () => void> = {
      day: () => date.setDate(date.getDate() + value),
      year: () => date.setFullYear(date.getFullYear() + value),
      month: () => date.setMonth(date.getMonth() + value),
    };
    variants[type]();
    return date;
  }

  getAge(defaultDate?: TDate) {
    const birthDate = this.parseDate(this.parseDate(defaultDate));
    const today = new Date();
    const year = today.getFullYear() - birthDate.getFullYear();
    const month = today.getMonth() - birthDate.getMonth();
    const day = today.getDate() - birthDate.getDate();

    if (month < 0) return year - 1;
    if (month === 0 && day < 0) return year - 1;
    return year;
  }

  isAdult(defaultDate?: TDate) {
    return this.getAge(this.parseDate(defaultDate)) >= 18;
  }

  checkIssuedDate(DOBLocaleString: string, issuedLocaleString: string) {
    const age = this.getAge(DOBLocaleString);
    const birthDate = this.parseDate(DOBLocaleString);
    const issuedDate = this.parseDate(issuedLocaleString);
    const issuedYear = issuedDate.getFullYear() - birthDate.getFullYear();

    if (age < 20 && issuedYear < 14) return false;
    if (age >= 20 && age < 45 && issuedYear < 20) return false;
    if (age >= 45 && issuedYear < 45) return false;
    return true;
  }

  getExpirationDate(DOBLocaleString?: TDate): Date {
    const age = this.getAge(DOBLocaleString);
    const birthDate = this.parseDate(DOBLocaleString);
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
  }

  getDaysForExpire(date: TDate): number {
    const currentDate = new Date();
    const expiry = this.parseDate(date);
    const timeDifference = expiry.getTime() - currentDate.getTime();

    // Если дата истечения в прошлом, возвращаем сразу 0 дней
    if (timeDifference < 0) {
      return 0;
    }

    const daysRemaining = Math.ceil(timeDifference / (1000 * 3600 * 24));

    return daysRemaining;
  }

  getDate(date: TDate, monthFormat: Intl.DateTimeFormatOptions['month'] = 'long') {
    const parsedDate = new Date(date);
    return parsedDate.toLocaleDateString('ru-RU', {
      day: '2-digit',
      month: monthFormat,
      year: 'numeric',
    } as Intl.DateTimeFormatOptions);
  }

  getDateToBackend(date: TDate) {
    const parsedDate = new Date(date);
    const month = parsedDate.getMonth() + 1;
    const day = parsedDate.getDate();

    return `${parsedDate.getFullYear()}-${month > 9 ? month : '0' + month}-${day > 9 ? day : '0' + day}`;
  }

  getDatePlusOneDay = (date: TDate) => {
    const formattedDate = new Date(date);
    formattedDate.setDate(formattedDate.getDate() + 1);
    return this.parseDate(formattedDate, 'string');
  };

  isDateValid = (date: Date) => {
    if (!date) return false;

    const currentYear = new Date().getFullYear();
    return (
      isValid(date) && date.getFullYear() >= currentYear - 70 && date.getFullYear() <= currentYear
    );
  };
}

export const dateUtils = new DateUtils();
