import { FC, useState } from 'react';
import { useParams } from 'react-router-dom';
import CustomerDetailsTabs from 'widgets/CustomerDetailsTab';
import DetailsHeader from 'shared/ui/DetailsHeader';

import { mockCards as initialMockCards } from 'shared/utils/data/MockData/MockCards';
import { TStatus } from 'shared/types';

const CustomerDetails: FC = () => {
  const { id } = useParams<{ id: string }>();
  const client = initialMockCards.find((item) => String(item.id) === id);

  const [isEditMode, setIsEditMode] = useState(false);
  const [currentStatus, setCurrentStatus] = useState<TStatus>(client?.status ?? '');

  if (!client) return null;

  const handleEdit = () => setIsEditMode(true);
  const handleCancel = () => setIsEditMode(false);
  const handleSave = () => {
    setIsEditMode(false);
  };

  return (
    <>
      <DetailsHeader
        client={client}
        isEditMode={isEditMode}
        currentStatus={currentStatus}
        setCurrentStatus={setCurrentStatus}
        onEdit={handleEdit}
        onCancel={handleCancel}
        onSave={handleSave}
      />
      <br />
      <CustomerDetailsTabs
        client={client}
        isEditMode={isEditMode}
        currentStatus={currentStatus}
        setCurrentStatus={setCurrentStatus}
      />
    </>
  );
};

export default CustomerDetails;
