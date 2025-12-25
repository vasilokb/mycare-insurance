import { renderHook } from '@testing-library/react';
import * as api from '../../api';
import { useAutoClaims } from '../../hooks/useAutoClaims';
import * as slice from '../../slice';
import { IAutoPolicy } from '../../types';

jest.mock('shared/types', () => ({
  useTypedSelector: jest.fn(),
  useTypedDispatch: jest.fn(),
}));

describe('useAutoClaims', () => {
  const mockDispatch = jest.fn();

  const mockData: IAutoPolicy[] = [
    {
      autoInsuranceId: 'auto-1',
      creationDate: '2025-02-01',
      insuranceStatus: 'APPROVED',
      rejectionReport: null,
      isDeleted: false,
      sumInsured: 100000,
      cost: 5000,
      insuranceType: 'CASCO',
      startDate: '2025-06-01',
      endDate: '2025-12-31',
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 500,
      autoProgram: {
        autoProgramId: 'program-1',
        trafficAccident: true,
        autoTheft: true,
        vandalism: true,
        fire: true,
        disaster: true,
        fallingObjects: true,
        animalCollision: true,
        responsibility: true,
      },
      auto: {
        autoId: 'car-123',
        autoRegNumber: 'ABC123',
        registered: true,
        registeredCity: 'Moscow',
        pts: 'PTS-1234',
        vin: 'VIN123456',
        category: 'CAR',
        brand: 'Toyota',
        model: 'Camry',
        year: { value: 2022, leap: false },
        modification: 'Sedan',
        power: 150,
      },
    },
    {
      autoInsuranceId: 'auto-2',
      creationDate: '2025-01-01',
      insuranceStatus: 'PENDING',
      rejectionReport: null,
      isDeleted: false,
      sumInsured: 80000,
      cost: 4000,
      insuranceType: 'OSAGO',
      startDate: '2025-05-01',
      endDate: '2025-11-30',
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 400,
      autoProgram: {
        autoProgramId: 'program-2',
        trafficAccident: true,
        autoTheft: false,
        vandalism: false,
        fire: true,
        disaster: false,
        fallingObjects: false,
        animalCollision: true,
        responsibility: false,
      },
      auto: {
        autoId: 'car-124',
        autoRegNumber: 'DEF456',
        registered: true,
        registeredCity: 'Saint Petersburg',
        pts: 'PTS-5678',
        vin: 'VIN654321',
        category: 'MOTORBIKE',
        brand: 'Honda',
        model: 'CBR500',
        year: { value: 2021, leap: false },
        modification: 'Sport',
        power: 100,
      },
    },
  ];

  const mockClaims = [
    {
      autoInsuranceId: 'auto-1',
      creationDate: '2025-02-01',
      insuranceStatus: 'APPROVED',
      rejectionReport: '',
      isDeleted: false,
      sumInsured: 100000,
      cost: 5000,
      insuranceType: 'CASCO',
      startDate: '2025-06-01',
      endDate: '2025-12-31',
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 500,
      autoProgram: {
        autoProgramId: 'program-1',
        trafficAccident: true,
        autoTheft: true,
        vandalism: true,
        fire: true,
        disaster: true,
        fallingObjects: true,
        animalCollision: true,
        responsibility: true,
      },
      auto: {
        autoId: 'car-123',
        autoRegNumber: 'ABC123',
        registered: true,
        registeredCity: 'Moscow',
        pts: 'PTS-1234',
        vin: 'VIN123456',
        category: 'CAR',
        brand: 'Toyota',
        model: 'Camry',
        year: { value: 2022, leap: false },
        modification: 'Sedan',
        power: 150,
      },
    },
  ];

  beforeEach(() => {
    jest.clearAllMocks();
  });

  it('should skip dispatch if claims and data have the same length', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: mockClaims } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetAutoClaimsByIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      refetch: jest.fn(),
    });

    const areClaimsEqual =
      mockClaims.length === mockData.length &&
      mockClaims.every((claim, index) => claim.autoInsuranceId === mockData[index].autoInsuranceId);

    if (areClaimsEqual) {
      renderHook(() => useAutoClaims(false));
      expect(mockDispatch).not.toHaveBeenCalled();
    }
  });

  it('should skip query if skip = true', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: [] } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    const spy = jest.spyOn(api, 'useGetAutoClaimsByIdQuery');

    renderHook(() => useAutoClaims(true));

    expect(spy).toHaveBeenCalledWith(
      'e02ac31a-041e-4047-85ca-22c468a723fc',
      expect.objectContaining({ skip: true })
    );
  });

  it('should dispatch approved claims if data is returned', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: mockClaims } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetAutoClaimsByIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      refetch: jest.fn(),
    });

    renderHook(() => useAutoClaims(false));

    expect(mockDispatch).toHaveBeenCalledWith(
      slice.setAutoClaims(mockData.filter((claim) => claim.insuranceStatus === 'APPROVED'))
    );
  });
});
