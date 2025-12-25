import { useNavigate, generatePath } from 'react-router-dom';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { useGetTravelByUserIdQuery } from '@packages/shared/src/entities/travel';
import { ITravelInsurance } from '@packages/shared/src/entities/travel/types';

export const AviationAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetTravelByUserIdQuery({
    path: '/insurance',
    id: '/10111681-d18f-4830-ac25-c1f3460d6311',
  });

  const handelClick = (row: ITravelInsurance) => {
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
