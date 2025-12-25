import LoadingButton from '@mui/lab/LoadingButton';
import { Box, Button } from '@mui/material';
import Modal from '@mui/material/Modal';
import Typography from '@mui/material/Typography';
import { TRAVEL_INSURANCE } from 'constants/url';
import { FormStateContext } from 'pages/DMS/ApplicationFilling/DMSApplicationFilling';
import * as React from 'react';
import { FC, useContext } from 'react';
import { useFormContext } from 'react-hook-form';
import styles from '../../../../../../shared/ui/FormFillingPageBlocks/FormNavigation/FormNavigation.module.scss';
const style = {
  position: 'absolute',
  top: '50%',
  left: '50%',
  transform: 'translate(-50%, -50%)',
  width: 400,
  bgcolor: 'background.paper',
  border: '2px solid #000',
  boxShadow: 24,
  p: 4,
};
type Props = {
  handleBackward: () => void;
  fields2: string[];
  setActiveStep: React.Dispatch<React.SetStateAction<number>>;
};

export const NavigatTravel: FC<Props> = ({ handleBackward, fields2 }) => {
  const [open, setOpen] = React.useState(false);
  const [messager, setMessager] = React.useState('');
  const handleOpen = () => setOpen(true);
  const handleClose = () => setOpen(false);

  const isLoading = useContext(FormStateContext);

  const { getValues, trigger, reset } = useFormContext();

  const handleClick = async () => {
    const isValidated = await trigger(fields2);

    if (isValidated) {
      const post = getValues();

      const bodyPost = {
        cancellation: post.cancellation, //
        accident: post.accident, //
        personalItem: false,
        apartment: post.apartment, //
        pregnancyСomplication: false,
        birthdate: post.insuredBirthDate, //
        country: post.visitCountry, //
        travelProgramType: post.program, //
        medicalCost: post.medicalExpenses, //
        medicalTransportation: post.medicalTransportation, //
        deathRepatriation: true,
        emergStomatology: false,
        transportCost: false,
        urgentMessages: false,
        lostDocument: false,
        legalSupport: false,
        baggage: post.baggage, //
        thirdLiability: false,
        observation: false,
        individualId: post.individualId,
        insuranceStatus: 'PENDING',
        sport: post.typesSport, //
        startDate: post.travelDate.visitStartDate, //
        endDate: post.travelDate.visitEndDate, //
        sumInsured: 1500000,
        cost: post.cost, //
        instalment: '1 платёж',
      };
      fetch(TRAVEL_INSURANCE, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(bodyPost),
      })
        .then((resp) => resp.json())
        .then((data) => {
          setMessager(data.travelInsuranceId);
        })
        .finally(() => {
          handleOpen();
        })
        // eslint-disable-next-line no-console
        .catch((e) => console.log(e));
      reset();
    } else {
      //если данные не валидны
    }
  };

  return (
    <>
      <Modal
        open={open}
        onClose={handleClose}
        aria-labelledby="modal-modal-title"
        aria-describedby="modal-modal-description"
      >
        <Box sx={style}>
          <Typography id="modal-modal-title" variant="h6" component="h2">
            Text in a modal
          </Typography>
          <Typography id="modal-modal-description" sx={{ mt: 2 }}>
            {messager}
          </Typography>
        </Box>
      </Modal>
      <nav className={styles.nav}>
        <Button
          className={styles.backButton}
          type="button"
          onClick={handleBackward}
          variant="outlined"
        >
          Назад
        </Button>
        <Box sx={{ flex: '1 1 auto' }} />
        <LoadingButton
          className={styles.sendButton}
          loading={isLoading}
          disabled={isLoading}
          onClick={handleClick}
          type="submit"
          variant="contained"
        >
          Отправить
        </LoadingButton>
      </nav>
    </>
  );
};
