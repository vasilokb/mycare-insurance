import { renderHook } from '@testing-library/react';
import * as api from '../../api';
import { usePropertyClaims } from '../../hooks/usePropertyClaims';
import * as slice from '../../slice';
import { IPropertyPolicy } from '../../types';

jest.mock('shared/types', () => ({
  useTypedSelector: jest.fn(),
  useTypedDispatch: jest.fn(),
}));

describe('usePropertyClaims', () => {
  const mockDispatch = jest.fn();

  const mockData: IPropertyPolicy[] = [
    {
      propertyInsuranceId: 'property-2',
      individualId: 'user-1',
      address: null,
      cost: 3000,
      creationDate: '2025-02-01',
      startDate: '2025-07-01',
      endDate: '2025-12-31',
      insuranceStatus: 'APPROVED',
      parentInsuranceId: 'parent-1',
      rejectionReport: null,
      rejectionDate: null,
      sumInsured: 200000,
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 200,
      companyId: null,
      propertyId: {
        propertyId: 'property-123',
        square: 150,
        costOfProperty: 50000,
        costOfFinishing: 5000,
        yearBuild: 1990,
        propertyType: 'HOUSE_PROPERTY',
        wallMaterial: 'WOODEN',
        usage: 'SELF',
        thirdLiability: true,
      },
      risksTheft: true,
      risksFire: true,
      risksFlooding: false,
      risksDisasters: true,
      documents: 'document1.pdf',
    },
    {
      propertyInsuranceId: 'property-3',
      individualId: 'user-2',
      address: null,
      cost: 2500,
      creationDate: '2025-01-01',
      startDate: '2025-06-01',
      endDate: '2025-11-30',
      insuranceStatus: 'PENDING',
      parentInsuranceId: 'parent-2',
      rejectionReport: null,
      rejectionDate: null,
      sumInsured: 150000,
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 150,
      companyId: null,
      propertyId: null,
      risksTheft: true,
      risksFire: false,
      risksFlooding: true,
      risksDisasters: false,
      documents: 'document2.pdf',
    },
  ];

  const mockClaims = [
    {
      propertyInsuranceId: 'property-1',
      individualId: 'user-1',
      address: { street: '123 Elm Street', city: 'Springfield', country: 'USA' },
      cost: 1000,
      creationDate: '2025-01-01',
      startDate: '2025-05-01',
      endDate: '2025-11-30',
      insuranceStatus: 'APPROVED',
      parentInsuranceId: 'parent-1',
      rejectionReport: '',
      rejectionDate: '',
      sumInsured: 50000,
      paymentFrequency: 'ONCE_IN_THREE_MONTHS',
      paymentSum: 100,
      companyId: '1',
      propertyId: {
        propertyId: 'property-123',
        square: 150,
        costOfProperty: 50000,
        costOfFinishing: 5000,
        yearBuild: 1990,
        propertyType: 'HOUSE_PROPERTY',
        wallMaterial: 'WOODEN',
        usage: 'SELF',
        thirdLiability: true,
      },
      risksTheft: true,
      risksFire: false,
      risksFlooding: false,
      risksDisasters: true,
      documents: 'document1.pdf',
    },
  ];

  beforeEach(() => {
    jest.clearAllMocks();
  });

  it('should skip dispatch if claims and data have the same length', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: mockData } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetPropertyClaimsByUserIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      refetch: jest.fn(),
    });

    renderHook(() => usePropertyClaims(false));

    expect(mockDispatch).not.toHaveBeenCalled();
  });

  it('should skip query if skip = true', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: [] } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    const spy = jest.spyOn(api, 'useGetPropertyClaimsByUserIdQuery');

    renderHook(() => usePropertyClaims(true));

    expect(spy).toHaveBeenCalledWith(
      '3fa85f64-5717-4562-b3fc-2c963f66afa6',
      expect.objectContaining({ skip: true })
    );
  });

  it('should dispatch approved claims if data is returned', () => {
    (require('shared/types').useTypedSelector as jest.Mock).mockImplementation((fn) =>
      fn({ property: { claims: mockClaims } })
    );
    require('shared/types').useTypedDispatch.mockReturnValue(mockDispatch);

    jest.spyOn(api, 'useGetPropertyClaimsByUserIdQuery').mockReturnValue({
      data: mockData,
      isLoading: false,
      isError: false,
      refetch: jest.fn(),
    });

    renderHook(() => usePropertyClaims(false));

    const approvedClaims = mockData.filter((claim) => claim.insuranceStatus === 'APPROVED');

    expect(mockDispatch).toHaveBeenCalledWith(slice.setPropertyClaims(approvedClaims));
  });
});
