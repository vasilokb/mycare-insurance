export const adaptFormValues = (formValues: object): object => {
  if ('dateOfBirthOfInsured' in formValues) {
    formValues.dateOfBirthOfInsured = new Date(String(formValues.dateOfBirthOfInsured));
  }
  if ('dateOfBirth' in formValues) {
    formValues.dateOfBirth = new Date(String(formValues.dateOfBirth));
  }
  if ('dateIssuedDocument' in formValues) {
    formValues.dateIssuedDocument = new Date(String(formValues.dateIssuedDocument));
  }
  if ('insuranceStartDate' in formValues) {
    formValues.insuranceStartDate = new Date(String(formValues.insuranceStartDate));
  }
  if ('insuranceEndDate' in formValues) {
    formValues.insuranceEndDate = new Date(String(formValues.insuranceEndDate));
  }

  return formValues;
};
