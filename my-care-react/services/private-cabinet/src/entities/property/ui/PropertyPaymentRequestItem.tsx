import { Typography } from '@mui/material';
import { FC } from 'react';
import { getAddress } from 'shared/utils/getAddress';
import { IPropertyPaymentRequest } from '../types';

interface IProps {
  request: IPropertyPaymentRequest;
}

const PropertyPaymentRequestItem: FC<IProps> = ({ request }) => {
  const { address, claimStatus, dateOfIncident, propertyTypeDescription } = request;

  return (
    <>
      <Typography variant="h6">{getAddress(address)}</Typography>
      <Typography>claimStatus: {claimStatus}</Typography>
      <Typography>dateOfIncident: {dateOfIncident}</Typography>
      <Typography>propertyTypeDescription: {propertyTypeDescription}</Typography>
    </>
  );
};

export default PropertyPaymentRequestItem;
