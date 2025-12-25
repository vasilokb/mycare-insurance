import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { useGetHouseQuery } from 'redux/service/HouseApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';

export const HouseAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetHouseQuery(
    'indihouse/1f258gf87-5d6g-8h3a-d4c5-1f258gf52'
  );
  //TODO id некорректный, исправить когда будут данные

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
