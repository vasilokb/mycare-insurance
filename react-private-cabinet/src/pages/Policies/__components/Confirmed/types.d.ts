export type PolicyCardEntity = {
  type: string;
  policyId: string;
  policyDuration: string;
  payload: {
    [key: string]: number | string | string[];
  };
};
