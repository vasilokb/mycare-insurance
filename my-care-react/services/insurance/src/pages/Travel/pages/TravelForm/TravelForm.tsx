import { Box, Modal, Typography } from '@mui/material';
import React, { createContext } from 'react';
import { FormProvider, useForm } from 'react-hook-form';
import { FormFillingPageContainer } from 'shared/ui/FormFillingPageBlocks/FormFillingPageContainer';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { Info } from './components/Info';
// import { TravelFormSchema } from './schema';
import { zodResolver } from '@hookform/resolvers/zod';
// import { FormBlock } from 'shared/ui/FormFillingPageBlocks/FormBlock';
import { Options } from './components/Options';
// import { Application } from './components/Application/Application';
import type { OptionsForm } from 'pages/Travel/types';
// import { schemeOption } from './components/Options/shemeOption';
import { TRAVEL_INSURANCE } from 'constants/url';
import { OptionsSchema } from './components/Options/schema';
import { FormaterDate } from './components/utilits/formatedDate';
// import { formatDate } from 'date-fns';

// * Тут находится вся форма, которая хранит в себе Calculation и Application стадии
// TODO create validation rules
// TODO create form type for shared UI
// TODO create form and fields
// TODO create Modal for form application
export const FormStateContext = createContext(false);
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
export const TravelForm = () => {
  const [open, setOpen] = React.useState(false);
  const [messager, setMessager] = React.useState('');
  const handleOpen = () => setOpen(true);
  const handleClose = () => setOpen(false);
  const methods = useForm<OptionsForm>({
    resolver: zodResolver(OptionsSchema),
    mode: 'all',
    defaultValues: {
      medicalExpenses: true,
      medicalTransportation: true,
      repatriation: true,
      transportationExpenses: true,
      urgentMessages: true,
      program: 'BASIC',
      thirdPartyLiability: false,
      pregnancyComplication: false,
      personalBelongings: false,
      observation: false,
      documentLoss: false,
      legalAssistance: false,
      emergencyDentalCare: false,
      cancelVisit: false,
      luggageInsurance: false,
      apartment: false,
      accident: false,
    },
  });

  const onSubmit = (data: Record<string, string>) => {
    const insuredBirthDate = FormaterDate(data.insuredBirthDate);
    const visitStartDate = FormaterDate(data.travelDate.visitStartDate);
    const visitEndDate = FormaterDate(data.travelDate.visitEndDate);
    const post = {
      lostDocuments: data.documentLoss,
      travelInsuranceRequest: false,
      baggage: data.luggageInsurance,
      cancellation: data.cancelVisit,
      accident: data.accident,
      personalItem: data.personalBelongings,
      apartment: data.apartment,
      pregnancyComplication: data.pregnancyComplication,
      birthdate: insuredBirthDate,
      country: data.visitCountry,
      travelProgramType: data.program,
      medicalCost: true,
      medicalTransportation: data.medicalTransportation,
      deathRepatriation: true,
      emergStomatology: data.emergencyDentalCare,
      transportCost: false,
      urgentMessages: data.urgentMessages,
      legalSupport: data.legalAssistance,
      thirdLiability: data.thirdPartyLiability,
      observation: data.observation,
      individualId: data.individualId,
      insuranceStatus: 'PENDING',
      sport: data.typesSport,
      startDate: visitStartDate,
      endDate: visitEndDate,
      sumInsured: 1500000,
      cost: 2000,
      instalment: data.paymentFrequency,
    };
    fetch(TRAVEL_INSURANCE, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(post),
    })
      .then((resp) => resp.json())
      .then((data) => {
        setMessager(data);
      })
      .finally(() => {
        handleOpen();
      })
      .catch((e) => console.log(e));
  };

  return (
    <PageWithAnimation>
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
      <FormProvider {...methods}>
        <Box
          bgcolor="background.paper"
          color="text.primary"
          onSubmit={methods.handleSubmit(onSubmit)}
          component="form"
        >
          <FormFillingPageContainer title="Страхование Путешествия" subTitle="">
            <Options />
            {/* <FormBlock
              Calculation={Options}
              Application={Application}
              fields={
                [
                  'visitCountry',
                  'insuredBirthDate',
                  'travelDate',
                  'program',
                  'paymentFrequency',
                  'typesSport',
                ]
              }
            /> */}
            <Info />
          </FormFillingPageContainer>
        </Box>
      </FormProvider>
    </PageWithAnimation>
  );
};
