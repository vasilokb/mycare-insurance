import { useFormContext } from 'react-hook-form';
import { INews } from '@packages/shared/src/entities/info';

export const ArrSort = (data: INews[], toggle: boolean) => {
  const { watch } = useFormContext();
  const [dataStart, dataEnd] = watch(['dataStart', 'dataEnd']);

  const newsArray = data?.filter(
    (time) => new Date(time.publicationDatetime).getTime() < new Date(dataEnd).getTime()
  );
  const Array = newsArray?.filter(
    (time) => new Date(time.publicationDatetime).getTime() > new Date(dataStart).getTime()
  );

  if (toggle) {
    return Array.sort((a, b) =>
      new Date(a.publicationDatetime).getTime() < new Date(b.publicationDatetime).getTime() ? 1 : -1
    );
  } else {
    return Array.sort((a, b) =>
      new Date(a.publicationDatetime).getTime() > new Date(b.publicationDatetime).getTime() ? 1 : -1
    );
  }
};
