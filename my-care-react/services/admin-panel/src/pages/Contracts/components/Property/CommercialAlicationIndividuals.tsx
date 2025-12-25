import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { useGetCommercialQuery } from 'redux/service/CommercialApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';

export const CommercialAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetCommercialQuery(
    'propertyinsurance/1b2e8fef-06f7-4dc4-848b-b26dc5ebf728'
  );

  const handelClick = (row: ITravelData) => {
    navigate(generatePath(adminPanelRoutes.applicationCommercial, { id: row.travelInsuranceId }), {
      state: row,
    });
  };

  return (
    <ApplicationIndividuals
      handelClick={handelClick}
      data={data}
      isLoading={isLoading}
      isError={isError}
    />
  );
};
