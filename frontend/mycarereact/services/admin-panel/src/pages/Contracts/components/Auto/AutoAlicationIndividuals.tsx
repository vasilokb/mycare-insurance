import { generatePath, useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';
import { useGetAutoByIdQuery } from '@packages/shared/src/entities/auto/api';
import { TFullAutoInsurance } from '@packages/shared/src/entities/auto';

export const AutoAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetAutoByIdQuery({
    from: 'auto-insurance',
    id: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf778',
  });
  const handelClick = (row: TFullAutoInsurance) => {
    navigate(generatePath(adminPanelRoutes.applicationAuto, { id: row.autoInsuranceId }), {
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
