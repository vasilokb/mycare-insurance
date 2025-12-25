export class StringUtils {
  static getCurrency(
    value: number | string,
    currency = 'USD',
    locales: Intl.LocalesArgument = 'en-US'
  ): string {
    if (typeof +value !== 'number') return value + '';

    const formatter = new Intl.NumberFormat(locales, {
      style: 'currency',
      currency,
    });

    return formatter.format(+value);
  }

  static toRub(value: number | string): string {
    return this.getCurrency(value, 'RUB', 'ru-Ru');
  }
}
