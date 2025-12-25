import { Dialog, DialogContent, DialogContentText } from '@mui/material';
import { FormStateContext } from 'pages/DMS/ApplicationFilling/DMSApplicationFilling';
import { FC, useContext, useState } from 'react';
import { useFormContext } from 'react-hook-form';
import { Navigation } from 'shared/ui/FormFillingPageBlocks/Navigation/Navigation';
import { getAviationInsurance } from '../api/getAviationInsurance';

type Props = {
  handleBackward: () => void;
};

export const AviationNavigate: FC<Props> = ({ handleBackward }) => {
  const isLoading = useContext(FormStateContext);
  const [open, setOpen] = useState<boolean>(false);
  const [isError, setIsError] = useState<boolean>(false);
  const { trigger, getValues } = useFormContext();

  const handleClose = () => {
    setOpen(false);
  };

  const handleClick = async () => {
    const isValidated = await trigger([
      'registrationNumber',
      'operatorName',
      'certificateNumber',
      'certificateValidity',
    ]);
    if (isValidated) {
      const values = getValues();

      try {
        const data = await getAviationInsurance(values);
        if (!data.travelInsuranceId) {
          setIsError(true);
        }
        setOpen(true);
      } catch (err) {
        setOpen(true);
        setIsError(true);
      }
    }
  };

  return (
    <>
      <Dialog open={open} onClose={handleClose}>
        <DialogContent>
          <DialogContentText>
            {isError ? 'Что-то пошло не так, попробуйте позже' : 'Успешно отправлено'}
          </DialogContentText>
        </DialogContent>
      </Dialog>
      <Navigation handleSubmit={handleClick} handleBackward={handleBackward} />
    </>
  );
};
