import { useNavigate, generatePath } from 'react-router-dom';
import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { useGetAviationQuery } from 'redux/service/AviationApi';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';

export const AviationAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetAviationQuery(
    'insurance/10111681-d18f-4830-ac25-c1f3460d6311'
  );

  const handelClick = (row: ITravelData) => {
    navigate(generatePath(adminPanelRoutes.applicationAviation, { id: row.travelInsuranceId }), {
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
