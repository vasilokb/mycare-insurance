import { ITravelData } from 'pages/Contracts/types/typesTravel';
import { generatePath, useNavigate } from 'react-router-dom';
import { useGetAutoQuery } from 'redux/service/AutoApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { ApplicationIndividuals } from '../ApplicationIndividuals';

export const AutoAlicationIndividuals = () => {
  const navigate = useNavigate();

  const { data, isLoading, isError } = useGetAutoQuery(
    'auto-insurance/1b2e8fef-06f7-4dc4-848b-b26dc5ebf778'
  );

  const handelClick = (row: ITravelData) => {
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
