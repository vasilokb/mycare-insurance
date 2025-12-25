import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { useGetFlatQuery } from 'redux/service/FlatApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';

export const FlatAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetFlatQuery(
    'insurance/1f258gf87-5d6g-8h3a-d4c5-1f258gf52'
  );
  //TODO id некорректный, исправить когда будут данные

  const handelClick = (row: ITravelData) => {
    navigate(generatePath(adminPanelRoutes.applicationFlat, { id: row.travelInsuranceId }), {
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
