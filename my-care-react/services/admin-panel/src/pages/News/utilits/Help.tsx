import { useFormContext } from 'react-hook-form';
import { Draft, News } from '../MockNews';

export const ArrSort = (data: News[] | Draft[], togle: boolean) => {
  const { watch } = useFormContext();
  const [dataStart, dataEnd] = watch(['dataStart', 'dataEnd']);

  const newsArray = data?.filter(
    (time) => new Date(time.publication_datetime).getTime() < new Date(dataEnd).getTime()
  );
  const Array = newsArray?.filter(
    (time) => new Date(time.publication_datetime).getTime() > new Date(dataStart).getTime()
  );

  if (togle) {
    return Array.sort((a, b) =>
      new Date(a.publication_datetime).getTime() < new Date(b.publication_datetime).getTime()
        ? 1
        : -1
    );
  } else {
    return Array.sort((a, b) =>
      new Date(a.publication_datetime).getTime() > new Date(b.publication_datetime).getTime()
        ? 1
        : -1
    );
  }
};
