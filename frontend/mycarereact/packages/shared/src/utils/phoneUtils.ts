class PhoneUtils {
  validatePhone(value: number | string): number {
    if (Number.isInteger(value) && value !== 0) {
      return +value;
    } else {
      throw new Error('Невалидный номер телефона');
    }
  }

  getPhone(value: number | string, code: string = '+7'): string {
    if (('' + value).length !== 10) return code + ' ' + new String(value).slice(0, 10);
    return code + (' ' + value).replace(/(\d{3})(\d{3})(\d{2})(\d{2})/, '($1) $2-$3-$4');
  }

  getClearPhone(value: string, code: string = '+7'): number {
    const newValue = +value.replace(code, '').replace(/\D/gi, '').slice(0, 10);
    return this.validatePhone(newValue);
  }
}

export const phoneUtils = new PhoneUtils();
