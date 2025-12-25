import { useNavigate, generatePath } from 'react-router-dom';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { useGetDmsByIdQuery } from '@packages/shared/src/entities/dms/api';
import { TDmsInsurance } from '@packages/shared/src/entities/dms/types';

export const DMSAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetDmsByIdQuery({
    from: 'agreement',
    id: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf727',
  });
  //TODO id некорректный, исправить когда будут данные
  const handelClick = (row: TDmsInsurance) => {
    navigate(generatePath(adminPanelRoutes.applicationAviation, { id: row.individual_id }), {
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
