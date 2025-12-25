import { useNavigate, generatePath } from 'react-router-dom';
import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { useGetAviationQuery } from 'redux/service/AviationApi';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';

export const DMSAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetAviationQuery(
    'agreements/1b2e8fef-06f7-4dc4-848b-b26dc5ebf727'
  );
  //TODO id некорректный, исправить когда будут данные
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
