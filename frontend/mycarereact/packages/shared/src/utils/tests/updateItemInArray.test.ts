import { IQuery } from '../../types';
import { updateItemInArray } from '../updateItemInArray';

type TQueryWithId = IQuery & { id: string };
const defaultObj = {
  id: '1',
  page: 1,
  size: 1,
  sort: ['created_at,desc'],
};

describe('updateItemInArray', () => {
  it('success update', () => {
    expect(updateItemInArray<TQueryWithId>('id', { id: '1', page: 3 }, [defaultObj])).toStrictEqual(
      [{ ...defaultObj, page: 3 }]
    );
  });

  it('id not found update', () => {
    expect(updateItemInArray<TQueryWithId>('id', { id: '2', page: 3 }, [defaultObj])).toStrictEqual(
      [{ ...defaultObj }]
    );
  });
});
