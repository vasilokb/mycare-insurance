import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { INews } from '@packages/shared/src/entities/info';
import { schemeDraft } from 'pages/News/components/Drafts/schemeDraft';

interface FormData {
  title: string;
  text: string;
  publication_datetime: Date;
  file?: File | string | null;
}

export const useNewsForm = (initialData: INews | null) => {
  const methods = useForm<FormData>({
    resolver: zodResolver(schemeDraft),
    defaultValues: {
      title: initialData?.title || '',
      text: initialData?.text || '',
      publication_datetime: initialData?.publicationDatetime
        ? new Date(initialData.publicationDatetime)
        : new Date(),
      file: initialData?.file || null,
    },
  });
  return methods;
};
