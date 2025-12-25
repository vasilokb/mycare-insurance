import { renderHook } from '@testing-library/react';
import { ITravelInsurance } from 'entities/travel/types';
import * as api from '../../api';
import { useTravelClaims } from '../../hooks/useTravelClaims';

jest.mock('shared/types', () => ({
  useTypedSelector: jest.fn(),
  useTypedDispatch: jest.fn(),
}));

describe('useTravelClaims', () => {
  const mockDispatch = jest.fn();
  const mockClaims: ITravelInsurance[] = [
    {
      travelInsuranceId: '1',
      creationDate: '2025-04-01',
      insuranceStatus: 'APPROVED',
      rejectionReport: null,
      startDate: '2025-06-01',
      endDate: '2025-06-30',
      isDeleted: null,
      sumInsured: 1000000,
      cost: 20000,
      instalment: 'THREE',
      travelProgram: null,
      aviationProgram: null,
    },
  ];

  const mockData: ITravelInsurance[] = [
    {
      travelInsuranceId: '2',
      creationDate: '2025-05-01',
      insuranceStatus: 'PENDING',
      rejectionReport: null,
      startDate: '2025-07-01',
      endDate: '2025-07-30',
      isDeleted: null,
      sumInsured: 500000,
      cost: 10000,
      instalment: 'SIX',
      travelProgram: null,
      aviationProgram: null,
    },
  ];

  beforeEach(() => {
    jest.clearAllMocks();
  });

  it('should skip dispatch if claims and data have same length', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ travel: { claims: mockData } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetTravelClaimsByUserIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      isSuccess: true,
      isUninitialized: false,
      refetch: jest.fn(),
      fulfilledTimeStamp: Date.now(),
    });

    const { rerender } = renderHook(() => useTravelClaims(false));

    rerender();

    expect(mockDispatch).not.toHaveBeenCalled();
  });

  it('should skip query if skip = true', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ travel: { claims: [] } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    const spy = jest.spyOn(api, 'useGetTravelClaimsByUserIdQuery');

    renderHook(() => useTravelClaims(true));

    expect(spy).toHaveBeenCalledWith(
      '10111681-d18f-4830-ac25-c1f3460d6311',
      expect.objectContaining({ skip: true })
    );
  });

  it('should return correct values', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ travel: { claims: mockClaims } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetTravelClaimsByUserIdQuery').mockReturnValue({
      data: mockClaims,
      isLoading: false,
      isError: false,
      isSuccess: true,
      isUninitialized: false,
      refetch: jest.fn(),
      fulfilledTimeStamp: Date.now(),
    });

    const { result } = renderHook(() => useTravelClaims());

    expect(result.current.claims).toEqual(mockClaims);
    expect(result.current.isLoading).toBe(false);
    expect(result.current.isError).toBe(false);
  });
});
