import { useState } from 'react';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { BlockNew } from '../ui/BlockNew';
import { useNews } from 'shared/hooks/useNews';
import { Modal } from '../ui/Modal/Modal';
import { FormProvider } from 'react-hook-form';
import { useNewsForm } from 'shared/hooks/useNewsForm';
import { AddDrafts } from '../components/Drafts/AddDrafts';
import { INews } from '@packages/shared/src/entities/info';

export const PublishNews = () => {
  const [showEditModal, setShowEditModal] = useState(false);
  const [editingItem, setEditingItem] = useState<INews | null>(null);
  const { news, isNewsLoading, isNewsError, refetchNews, deleteNews } = useNews();

  const formMethods = useNewsForm(editingItem);

  const handleDelete = async (id: string) => {
    await deleteNews(id);
    refetchNews();
  };

  const handleEdit = (item: INews) => {
    setEditingItem(item);
    setShowEditModal(true);
  };

  const handleCloseEditModal = () => {
    setShowEditModal(false);
    setEditingItem(null);
    refetchNews();
  };

  return (
    <div>
      <StyledNewsContainer>
        <BlockNew
          data={news || []}
          isLoading={isNewsLoading}
          isError={isNewsError}
          onDelete={handleDelete}
          onEdit={handleEdit}
          type='news'
        />
      </StyledNewsContainer>

      <Modal isOpen={showEditModal} onClose={handleCloseEditModal}>
        <FormProvider {...formMethods}>
          <AddDrafts type='news' onClose={handleCloseEditModal} editingItem={editingItem} />
        </FormProvider>
      </Modal>
    </div>
  );
};
