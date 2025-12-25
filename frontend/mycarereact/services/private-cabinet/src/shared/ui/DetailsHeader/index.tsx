import { FC } from 'react';
import { Box } from '@mui/material';

import { getStatusColors } from 'shared/utils/helpers/statusConfig';
import { TableRowData, TStatus } from 'shared/types';
import { useNavigate } from 'react-router-dom';
import StatusSelect from 'shared/ui/StatusSelect/StatusSelect';
import BackButton from 'shared/ui/BackButton';
import ClientInfo from 'shared/ui/ClientInfo/ClientInfo';
import StatusDisplay from 'shared/ui/StatusDisplay/StatusDisplay';
import EditButtons from 'shared/ui/EditButtons/EditButtons';

interface Props {
  client: TableRowData;
  isEditMode: boolean;
  currentStatus: TStatus;
  setCurrentStatus: (status: TStatus) => void;
  onEdit: () => void;
  onCancel: () => void;
  onSave: () => void;
}

const DetailsHeader: FC<Props> = ({
  client,
  isEditMode,
  currentStatus,
  setCurrentStatus,
  onEdit,
  onCancel,
  onSave,
}) => {
  const navigate = useNavigate();
  const statusColors = getStatusColors(currentStatus);
  if (!client) return null;

  return (
    <Box sx={{ borderBottom: '1px solid #e5e7eb', backgroundColor: '#fff' }} component='header'>
      <Box sx={{ px: 3, py: 2 }}>
        <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
            <BackButton onClick={() => navigate(-1)} />
            <ClientInfo organizationName={client.nameOfOrganization} />
          </Box>
          <Box sx={{ display: 'flex', gap: 3, alignItems: 'center' }}>
            {isEditMode ? (
              <StatusSelect
                currentStatus={currentStatus}
                setCurrentStatus={setCurrentStatus}
                colors={statusColors}
              />
            ) : (
              <StatusDisplay status={currentStatus} colors={statusColors} />
            )}
            <EditButtons
              isEditMode={isEditMode}
              onEdit={onEdit}
              onCancel={onCancel}
              onSave={onSave}
            />
          </Box>
        </Box>
      </Box>
    </Box>
  );
};

export default DetailsHeader;
