import { Box, Button, Modal, Typography } from '@mui/material';
import { useState } from 'react';
import { useLocation } from 'react-router-dom';
import { useAddAgreementAutoMutation } from 'redux/service/AutoApi';
import { useAddAgreementAviationMutation } from 'redux/service/AviationApi';
import { useAddAgreementBuildingMutation } from 'redux/service/BuildingApi';
import { useAddAgreementCommercialMutation } from 'redux/service/CommercialApi';
import { useAddAgreementDMSMutation } from 'redux/service/DMSApi';
import { useAddAgreementFlatMutation } from 'redux/service/FlatApi';
import { useAddAgreementHouseMutation } from 'redux/service/HouseApi';
import { useAddAgreementMutation } from 'redux/service/TravelApi';
import { useAddAgreementCargoMutation } from 'redux/service/СargoApi';
import { useAddAgreementConstructionWorkMutation } from 'redux/service/СonstructionWork';
interface Prop {
  str: string;
}
const ApproveAlication = (props: Prop) => {
  const [agrAlication] = useAddAgreementMutation();
  const [agrAviation] = useAddAgreementAviationMutation();
  const [agrAuto] = useAddAgreementAutoMutation();
  const [agrDMS] = useAddAgreementDMSMutation();
  const [agrHouse] = useAddAgreementHouseMutation();
  const [agrBuilding] = useAddAgreementBuildingMutation();
  const [agrFlat] = useAddAgreementFlatMutation();
  const [agrCommercial] = useAddAgreementCommercialMutation();
  const [agrCargo] = useAddAgreementCargoMutation();
  const [agrСonstructionWork] = useAddAgreementConstructionWorkMutation();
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
