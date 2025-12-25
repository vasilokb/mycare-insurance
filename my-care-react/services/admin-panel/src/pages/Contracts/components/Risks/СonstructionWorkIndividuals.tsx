import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { useNavigate, generatePath } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { useGetConstructionWorkQuery } from 'redux/service/СonstructionWork';

export const СonstructionWorkIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetConstructionWorkQuery(
    'risk_insurance/123e4567-e89b-12d3-a456-426614174000'
  );

  const handelClick = (row: ITravelData) => {
    navigate(generatePath(adminPanelRoutes.applicationHouse, { id: row.travelInsuranceId }), {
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
