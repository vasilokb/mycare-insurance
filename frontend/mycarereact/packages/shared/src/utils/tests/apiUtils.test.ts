import { apiUtils } from '../apiUtils';

describe('api utils', () => {
  // ---------------------  formQuery  -----------------------------
  test('formQuery', () => {
    expect(
      apiUtils.formQuery({
        page: 1,
        size: 1,
        sort: ['created_at,desc'],
      })
    ).toBe('page=1&size=1&sort=created_at,desc');
  });

  // ---------------------  parseQuery  -----------------------------
  test('parseQuery', () => {
    expect(apiUtils.parseQuery('page=1&size=1&sort=created_at,desc')).toStrictEqual({
      page: 1,
      size: 1,
      sort: ['created_at,desc'],
    });
  });
});
