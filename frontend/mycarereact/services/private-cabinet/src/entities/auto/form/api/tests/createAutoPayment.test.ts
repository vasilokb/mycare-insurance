import { formatDate } from 'shared/utils/date/dateUtils';
import { FormValuesWithoutUrlAndAgreement } from '../../types/types';
import { createRequestBody } from '../createAutoPayment';

describe('createRequestBody', () => {
  it('должен возвращать допустимое тело запроса', () => {
    const values: FormValuesWithoutUrlAndAgreement = {
      claimAmount: 15000,
      descriptionOfDamage: 'Поврежден капот',
      dateOfAccident: '2025-08-08',
      documentType: 'PHOTO',
      documentName: 'photo.jpg',
    };

    const result = createRequestBody(values as any);

    expect(result.claimAmount).toBe(15000);
    expect(result.descriptionOfDamage).toBe('Поврежден капот');
    expect(result.dataOfAccident).toBe(formatDate(values.dateOfAccident));
    expect(result.documents[0].documentUrl).toContain('photo.jpg');
  });
});
