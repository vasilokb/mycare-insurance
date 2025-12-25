import { IQuery } from '../types';

class ApiUtils {
  formQuery(query: Partial<IQuery>): string {
    const params = new URLSearchParams();

    for (const key in query) {
      if (Object.prototype.hasOwnProperty.call(query, key)) {
        const value = query[key as keyof typeof query];
        if (value === undefined || value === null || value === '') {
          continue;
        }
        if (Array.isArray(value)) {
          if (value.length > 0) {
            params.append(key, value.join(','));
          }
        } else {
          params.append(key, String(value));
        }
      }
    }
    return params.toString();
  }

  parseQuery(url: string): Partial<IQuery> {
    const params = new URLSearchParams(url);
    const result: Partial<IQuery> = {};

    params.forEach((value, key) => {
      if (key === 'sort') {
        result[key] = value.split(',');
      } else if (Number.isInteger(+value)) {
        result[key as keyof Partial<IQuery>] = +value as never;
      } else {
        result[key as keyof Partial<IQuery>] = value as never;
      }
    });
    return result;
  }
}

export const apiUtils = new ApiUtils();
