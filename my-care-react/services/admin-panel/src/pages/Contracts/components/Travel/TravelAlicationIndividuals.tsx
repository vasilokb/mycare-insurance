import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { useGetTravelQuery } from 'redux/service/TravelApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';

export const TravelAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetTravelQuery(
    'insurance/463df2c1-2869-4e0b-9b90-84911db39cfe'
  );

  const handelClick = (row: ITravelData) => {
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
