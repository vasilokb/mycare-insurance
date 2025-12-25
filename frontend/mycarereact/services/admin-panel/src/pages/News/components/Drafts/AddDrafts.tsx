import { useFormContext } from 'react-hook-form';
import { INews } from '@packages/shared/src/entities/info';
import { Box, Button } from '@mui/material';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { CommonDatePicker, CommonTextField } from 'shared/ui/FormFields/FormFields';
import { FileUploader } from '../FileUploader/FileUploader';
import { useNews } from 'shared/hooks/useNews';
import { useCallback, useEffect } from 'react';

interface Props {
  editingItem?: INews | null;
  type: 'news' | 'draft';
  onClose: () => void;
}

export const AddDrafts = ({ editingItem, type, onClose }: Props) => {
  const { control, handleSubmit, reset, trigger, getValues } = useFormContext();
  const { addDraft, updateNews } = useNews();

  useEffect(() => {
    reset({
      title: editingItem?.title || '',
      text: editingItem?.text || '',
      publication_datetime: editingItem?.publicationDatetime
        ? new Date(editingItem.publicationDatetime)
        : new Date(),
      file: editingItem?.file || null,
    });
  }, [editingItem, reset]);

  const onSubmit = useCallback(async () => {
    const values = getValues();
    const { title, text, publication_datetime, file } = values;
    const isValidated = await trigger(['title', 'text', 'publication_datetime', 'file']);
    if (!isValidated) {
      return;
    }

    try {
      const itemData: Partial<INews> = {
        title: title,
        text: text,
        publicationDatetime: publication_datetime.toISOString(),
        file: file,
        status: editingItem?.status || 'DRAFTED',
      };

      if (editingItem) {
        await updateNews(editingItem.newsId, itemData);
      } else {
        await addDraft(itemData);
        reset();
      }
      onClose();
    } catch (error) {
      console.error('Ошибка сохранения:', error);
    }
  }, [getValues, trigger, editingItem, updateNews, addDraft, onClose, reset]);

  return (
    <Box sx={{ p: 2, minWidth: 400, fontSize: 18 }}>
      <Box component='h2' sx={{ marginBottom: 2 }}>
        {editingItem ? 'Редактирование' : type === 'news' ? 'Новая новость' : 'Новый черновик'}
      </Box>
      <Box
        component='form'
        sx={{
          display: 'flex',
          flexDirection: 'column',
          gap: 2,
        }}
      >
        <CommonTextField control={control} name='title' label={FORM_FIELD_LABELS.title} />
        <CommonTextField
          control={control}
          name='text'
          label={FORM_FIELD_LABELS.text}
          multiline={true}
          rows={5}
        />
        <CommonDatePicker name='publication_datetime' control={control} label='Дата публикации' />
        <FileUploader name='file' label='Прикрепить файл' />
        <Button variant='contained' onClick={handleSubmit(onSubmit)}>
          {editingItem ? 'Сохранить изменения' : 'Создать'}
        </Button>
        <Button variant='outlined' onClick={onClose}>
          Отмена
        </Button>
      </Box>
    </Box>
  );
};
