import { autoSliceReducer, IAutoSliceState, autoActions } from './slice';
import { IAutoClaim } from './types';

const { setAutoClaims, updateAutoClaims, deleteAutoClaims, createAutoClaims } = autoActions;

const initValues = {
  claim: {
    id: 'pom23r9fej0fko',
    claimAmount: 1,
    autoAgreementNumber: 'MX-00000',
    dataOfAccident: '2025.04.25',
    dataOfClaim: '',
    claimStatus: 'APPROVED',
    reasonForRejection: '',
    descriptionOfDamage: '',
    documents: [],
  } as IAutoClaim,
  state: {
    claims: [],
    agreements: [],
    insurances: [],
  } as IAutoSliceState,
};

describe('auto slice', () => {
  it('should return the initial state', () => {
    expect(autoSliceReducer(initValues.state, setAutoClaims([]))).toStrictEqual(initValues.state);
  });

  it('should add item in state', () => {
    expect(autoSliceReducer(initValues.state, createAutoClaims(initValues.claim))).toStrictEqual({
      ...initValues.state,
      claims: [initValues.claim],
    });
  });
  it('should update item in state', () => {
    expect(
      autoSliceReducer(
        { ...initValues.state, claims: [initValues.claim] },
        updateAutoClaims({ claimAmount: 20, id: 'pom23r9fej0fko' } as IAutoClaim)
      )
    ).toEqual({
      ...initValues.state,
      claims: [{ ...initValues.claim, claimAmount: 20 }],
    });
  });
  it('should delete item in state', () => {
    expect(
      autoSliceReducer(
        { ...initValues.state, claims: [initValues.claim] },
        deleteAutoClaims('pom23r9fej0fko')
      )
    ).toEqual(initValues.state);
  });
});
