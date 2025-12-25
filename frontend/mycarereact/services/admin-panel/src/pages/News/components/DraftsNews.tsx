import { useState } from 'react';
import { BlockNew } from '../ui/BlockNew';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { Button } from '@mui/material';
import { AddDrafts } from './Drafts/AddDrafts';
import { useNews } from 'shared/hooks/useNews';
import { Modal } from '../ui/Modal/Modal';
import { FormProvider } from 'react-hook-form';
import { useNewsForm } from 'shared/hooks/useNewsForm';
import { INews } from '@packages/shared/src/entities/info';

export const DraftsNews = () => {
  const [showAddModal, setShowAddModal] = useState(false);
  const [editingItem, setEditingItem] = useState<INews | null>(null);
  const { drafts, isDraftsLoading, isDraftsError, refetchDrafts, deleteNews } = useNews();

  const formMethods = useNewsForm(editingItem);

  const handleDelete = async (id: string) => {
    await deleteNews(id);
    refetchDrafts();
  };

  const handleEdit = (item: INews) => {
    setEditingItem(item);
    setShowAddModal(true);
  };

  const handleOpenAddModal = () => {
    setEditingItem(null);
    setEditingItem(null);
    formMethods.reset();
    setShowAddModal(true);
  };

  const handleCloseAddModal = () => {
    setShowAddModal(false);
    setEditingItem(null);
    refetchDrafts();
  };

  return (
    <div>
      <Button variant='contained' onClick={handleOpenAddModal} sx={{ margin: '10px' }}>
        Добавить черновик
      </Button>
      <StyledNewsContainer>
        <BlockNew
          data={drafts || []}
          isLoading={isDraftsLoading}
          isError={isDraftsError}
          onDelete={handleDelete}
          onEdit={handleEdit}
          type='draft'
        />
      </StyledNewsContainer>

      <Modal isOpen={showAddModal} onClose={handleCloseAddModal}>
        <FormProvider {...formMethods}>
          <AddDrafts
            type='draft'
            onClose={handleCloseAddModal}
            editingItem={editingItem} // Передаем editingItem
          />
        </FormProvider>
      </Modal>
    </div>
  );
};
