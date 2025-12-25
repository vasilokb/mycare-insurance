import { generatePath, useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { useGetPropertyByUserIdQuery } from '@packages/shared/src/entities/property';
import { ITravelInsurance } from '@packages/shared/src/entities/travel';

export const CommercialAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetPropertyByUserIdQuery({
    id: '/1f258gf87-5d6g-8h3a-d4c5-1f258gf52',
    path: 'insurance',
  });
  //TODO запрос некорректный, исправить когда будут данные

  const handelClick = (row: ITravelInsurance) => {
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
