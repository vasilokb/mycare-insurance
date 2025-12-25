import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { useGetBuildingQuery } from 'redux/service/BuildingApi';

export const BuildingAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetBuildingQuery(
    'insurance/1f258gf87-5d6g-8h3a-d4c5-1f258gf52'
  );
  //TODO путь некорректный, исправить когда будут данные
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
