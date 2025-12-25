import { Button } from '@mui/material';
import { NewCard } from '../components/Card/NewCard';
import { Draft, News } from '../MockNews';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { useState } from 'react';
import { ArrSort } from '../utilits/Help';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { useFormContext } from 'react-hook-form';

interface Props {
  data: News[] | Draft[];
  onDelete: (id: string) => void;
}

export const BlockNew = ({ ...props }: Props) => {
  const [togle, setTogle] = useState(true);
  const [showSort, setShowSort] = useState(true);
  const { control, trigger, setValue } = useFormContext();
  const removSort = () => {
    setShowSort(true);
    setValue('dataStart', null);
    setValue('dataEnd', null);
  };
  const sortData = async () => {
    const isValidated = await trigger(['dataStart', 'dataEnd']);
    if (isValidated) {
      setTogle(!togle);
      setShowSort(false);
    }
  };

  return (
    <div>
      <InputWrapper
        LeftInput={<CommonDatePicker name="dataStart" control={control} label="start" />}
        RightInput={<CommonDatePicker name="dataEnd" control={control} label="End" />}
      />
      <Button onClick={sortData} sx={{ margin: '10px' }}>
        Сортировать
      </Button>
      <Button onClick={removSort} sx={{ margin: '10px' }}>
        сбросить сортировку
      </Button>
      <StyledNewsContainer>
        {showSort ? (
          <>
            {props.data.map((newElem) => (
              <NewCard key={newElem.news_id} newElem={newElem} onDelete={props.onDelete} />
            ))}
          </>
        ) : (
          <>
            {ArrSort(props.data, togle).map((newElem) => (
              <NewCard key={newElem.news_id} newElem={newElem} onDelete={props.onDelete} />
            ))}
          </>
        )}
      </StyledNewsContainer>
    </div>
  );
};
