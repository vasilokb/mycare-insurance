import { Box, Button, Modal, Typography } from '@mui/material';
import { useAddAutoAgreementMutation } from '@packages/shared/src/entities/auto/api';
import { useAddAgreementDMSMutation } from '@packages/shared/src/entities/dms/api';
import { useAddPropertyAgreementMutation } from '@packages/shared/src/entities/property/api';
import { useAddCiwAgreementMutation } from '@packages/shared/src/entities/risks/api';
import {
  useAddAviationAgreementMutation,
  useAddTravelAgreementMutation,
} from '@packages/shared/src/entities/travel';
import { useState } from 'react';
import { useLocation } from 'react-router-dom';
interface Prop {
  str: string;
}
const ApproveAlication = (props: Prop) => {
  const [agrAlication] = useAddTravelAgreementMutation();
  const [agrAviation] = useAddAviationAgreementMutation();
  const [agrAuto] = useAddAutoAgreementMutation();
  const [agrDMS] = useAddAgreementDMSMutation();
  const [agrHouse] = useAddPropertyAgreementMutation();
  const [agrBuilding] = useAddPropertyAgreementMutation();
  const [agrFlat] = useAddPropertyAgreementMutation();
  const [agrCommercial] = useAddPropertyAgreementMutation();
  const [agrCargo] = useAddCiwAgreementMutation();
  const [agrСonstructionWork] = useAddCiwAgreementMutation();
  const [error, setError] = useState('');
  const [response, setResponse] = useState(null);
  const [open, setOpen] = useState(false);
  const location = useLocation();
  const isAviation = location.pathname.includes('application-aviation');
  const isAuto = location.pathname.includes('application-auto');
  const isHouse = location.pathname.includes('application-property/house');
  const isFlat = location.pathname.includes('application-property/flat');
  const isBuilding = location.pathname.includes('application-property/building');
  const isCommercial = location.pathname.includes('application-property/commercial');
  const isСonstructionWork = location.pathname.includes('application-risks/constructionWork');
  const isCargo = location.pathname.includes('application-risks/cargo');
  const isDMS = location.pathname.includes('application-DMS');

  const handleOpen = () => {
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setError('');
    setResponse(null);
  };

  const approveAlication = async () => {
    try {
      let result;
      switch (true) {
        case isAviation:
          result = await agrAviation(`${props.str}`).unwrap();
          break;
        case isAuto:
          result = await agrAuto(`${props.str}`).unwrap();
          break;
        case isHouse:
          result = await agrHouse(`${props.str}`).unwrap();
          break;
        case isFlat:
          result = await agrFlat(`${props.str}`).unwrap();
          break;
        case isCargo:
          result = await agrCargo(`${props.str}`).unwrap();
          break;
        case isСonstructionWork:
          result = await agrСonstructionWork(`${props.str}`).unwrap();
          break;
        case isBuilding:
          result = await agrBuilding(`${props.str}`).unwrap();
          break;
        case isCommercial:
          result = await agrCommercial(`${props.str}`).unwrap();
          break;
        case isDMS:
          result = await agrDMS(`${props.str}`).unwrap();
          break;
        default:
          result = await agrAlication(`${props.str}`).unwrap();
      }
      setResponse(result);
    } catch (err) {
      setError(err);
    } finally {
      handleOpen();
    }
  };

  return (
    <>
      <Button onClick={approveAlication}>Одобрить</Button>
      <Modal open={open} onClose={handleClose}>
        <Box
          sx={{
            bgcolor: 'background.paper',
            borderRadius: 2,
            boxShadow: 24,
            p: 4,
            margin: 'auto',
            maxWidth: 400,
          }}
        >
          <Typography variant='h6' component='h2'>
            {response ? 'Одобрен' : 'Что-то пошло не так, повторите позже'}
          </Typography>
          <Typography sx={{ mt: 2 }}>{response?.autoAgreementId || error}</Typography>
          <Typography sx={{ mt: 2 }}>{response ? response.travelAgreementId : error}</Typography>
          <Button onClick={handleClose} sx={{ mt: 2 }} variant='contained'>
            Закрыть
          </Button>
        </Box>
      </Modal>
    </>
  );
};

export default ApproveAlication;
