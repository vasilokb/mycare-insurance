import { generatePath, useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { useGetTravelByUserIdQuery } from '@packages/shared/src/entities/travel';
import { ITravelInsurance } from '@packages/shared/src/entities/travel/types';

export const TravelAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetTravelByUserIdQuery({
    path: '/insurance',
    id: '/463df2c1-2869-4e0b-9b90-84911db39cfe',
  });

  const handelClick = (row: ITravelInsurance) => {
    navigate(generatePath(adminPanelRoutes.applicationTravel, { id: row.travelInsuranceId }), {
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
