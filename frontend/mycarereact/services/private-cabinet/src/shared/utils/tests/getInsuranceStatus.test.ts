import AccessTimeIcon from '@mui/icons-material/AccessTime';
import CloseIcon from '@mui/icons-material/Close';
import DoneIcon from '@mui/icons-material/Done';
import ElectricBoltIcon from '@mui/icons-material/ElectricBolt';
import { TInsuranceStatus } from 'shared/types';
import { insuranceStatuses } from '..';
import { getInsuranceStatus } from '../getInsuranceStatus';

describe('getInsuranceStatus', () => {
  it('возвращает правильную информацию о статусе для APPROVED', () => {
    const result = getInsuranceStatus('APPROVED');
    expect(result.text).toBe(insuranceStatuses.APPROVED);
    expect(result.icon).toBe(DoneIcon);
  });

  it('возвращает правильную информацию о статусе для PENDING', () => {
    const result = getInsuranceStatus('PENDING');
    expect(result.text).toBe(insuranceStatuses.PENDING);
    expect(result.icon).toBe(AccessTimeIcon);
  });

  it('возвращает правильную информацию о статусе для REJECTED', () => {
    const result = getInsuranceStatus('REJECTED');
    expect(result.text).toBe(insuranceStatuses.REJECTED);
    expect(result.icon).toBe(CloseIcon);
  });

  it('возвращает правильную информацию о статусе для CANCELLED', () => {
    const result = getInsuranceStatus('CANCELLED');
    expect(result.text).toBe(insuranceStatuses.CANCELLED);
    expect(result.icon).toBe(ElectricBoltIcon);
  });

  it('возвращает PENDING для неизвестного статуса', () => {
    const result = getInsuranceStatus('UNKNOWN' as unknown as TInsuranceStatus);
    expect(result.text).toBe(insuranceStatuses.PENDING);
    expect(result.icon).toBe(AccessTimeIcon);
  });
});
