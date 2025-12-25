import { renderHook } from '@testing-library/react';
import { IDmsPolicy } from 'entities/dms/types';
import * as api from '../../api';
import { useDmsPolicies } from '../../hooks/useDmsPolicies';

jest.mock('shared/types', () => ({
  useTypedSelector: jest.fn(),
  useTypedDispatch: jest.fn(),
}));

describe('useDmsPolicies', () => {
  const mockDispatch = jest.fn();

  const mockPolicies: IDmsPolicy[] = [
    {
      dmsInsuranceId: 'dms-1',
      addressId: 'address-1',
      creationDate: '2025-01-01',
      startDate: '2025-06-01',
      endDate: '2025-12-31',
      is_deleted: false,
      cost: 1000,
      payment_sum: 100,
      rejectionReport: null,
      insuranceStatus: 'APPROVED',
      paymentFrequency: 'ONCE_IN_MONTH',
      dmsProgram: {
        dmsProgramId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
        dmsType: 'BASIC',
        clinicService: true,
        hospitalization: true,
        stomatology: false,
        ambulance: true,
        callingDoctor: false,
      },
    },
  ];

  const mockData: IDmsPolicy[] = [
    {
      dmsInsuranceId: 'dms-2',
      addressId: 'address-2',
      creationDate: '2025-02-01',
      startDate: '2025-07-01',
      endDate: '2025-12-31',
      is_deleted: false,
      cost: 2000,
      payment_sum: 200,
      rejectionReport: null,
      insuranceStatus: 'PENDING',
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      dmsProgram: {
        dmsProgramId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
        dmsType: 'COMPREHENSIVE',
        clinicService: true,
        hospitalization: false,
        stomatology: true,
        ambulance: true,
        callingDoctor: true,
      },
    },
  ];

  beforeEach(() => {
    jest.clearAllMocks();
  });

  it('should skip dispatch if policies and data have same length', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ dms: { policies: mockData } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetDmsPolicyByUserIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      refetch: jest.fn(),
      fulfilledTimeStamp: Date.now(),
    });

    renderHook(() => useDmsPolicies(false));

    expect(mockDispatch).not.toHaveBeenCalled();
  });

  it('should skip query if skip = true', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ dms: { policies: [] } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    const spy = jest.spyOn(api, 'useGetDmsPolicyByUserIdQuery');

    renderHook(() => useDmsPolicies(true));

    expect(spy).toHaveBeenCalledWith(
      '19a03b87-811e-464b-ab79-3590d3345fe4',
      expect.objectContaining({ skip: true })
    );
  });

  it('should return correct values', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ dms: { policies: mockPolicies } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetDmsPolicyByUserIdQuery').mockReturnValue({
      data: mockPolicies,
      isLoading: true,
      isError: false,
      refetch: jest.fn(),
    });

    const { result } = renderHook(() => useDmsPolicies());

    expect(result.current.policies).toEqual(mockPolicies);
    expect(result.current.isLoading).toBe(true);
    expect(result.current.isError).toBe(false);
  });
});
