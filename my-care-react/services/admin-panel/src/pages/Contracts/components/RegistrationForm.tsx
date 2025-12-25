import { AppBar, Box, Button, ListItem, ListItemText } from '@mui/material';
import { NavLink, useLocation } from 'react-router-dom';
import ApproveAlication from 'redux/Action/ActionApplications';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import '../../Contracts/styles/travel.css';
import { Details } from './GeneralInformation/Details';
import { CountDay, ConvertTarif } from './Travel/Utilits';
import {
  ADDRESS_ITEMS,
  CONTACT_ITEMS,
  PROGRAM_ITEMS,
  PASSPORT_ITEMS,
  USER_ITEMS,
  VESSEL_ITEMS,
  COST_FLAT_ITEMS,
  COMPANY_ITEMS,
  DOCUMENT_ITEMS,
  CARGO_ITEMS,
  COST_RISKS_ITEMS,
} from '../constants/const';
import { TInsuranceItems } from '../types/types';

export const RegistrationForm = () => {
  const location = useLocation();
  const result = location.state;
  const countDay = CountDay(result);
  const tarif = ConvertTarif(result);
  const isAviation = location.pathname.includes('application-aviation');
  const isProperty = location.pathname.includes('application-property');
  const isHouse = location.pathname.includes('application-property/house');
  const isFlat = location.pathname.includes('application-property/flat');
  const isRisks = location.pathname.includes('application-risks/');
  const isCargo = location.pathname.includes('application-risks/cargo');
  const isСonstructionWork = location.pathname.includes('application-risks/constructionWork');

  const costInsuranceItems: TInsuranceItems = [
    { name: 'Страна', value: result.country },
    { name: 'Количество дней', value: countDay },
    { name: 'Тариф', value: tarif },
    { name: 'Дополнительные опции', value: 'Отмена поездки' },
    { name: 'Рассрочка', value: '3 месяца' },
  ];
  const policyItems: TInsuranceItems = [
    { name: `С ${result.startDate}`, value: `ПО ${result.endDate}` },
    { name: 'Рассчитанная стоимость', value: `${result.sumInsured} руб.` },
  ];
  const periodItems: TInsuranceItems = [{ name: `С ${result.startDate} ПО ${result.endDate}` }];
  const sumItem: TInsuranceItems = [{ name: `${result.sumInsured} руб.` }];
  const contributionItem: TInsuranceItems = [{ name: '100500 руб.' }];

  return (
    <Box
      sx={{
        width: '100%',
        display: 'flex',
        justifyContent: 'center',
        bgcolor: 'background.paper',
      }}
    >
      {result && (
        <Box position="relative">
          <NavLink
            to={adminPanelRoutes.applicationIndividuals}
            style={{
              padding: '20px',
              marginTop: '20px',
            }}
          >
            К списку заявок
          </NavLink>
          <AppBar
            position="absolute"
            color="default"
            sx={{
              top: '125px',
              left: '525px',
              width: '300px',
              height: isProperty ? '320px' : '200px',
              borderRadius: '20px',
              padding: '20px',
            }}
          >
            {!isProperty ? (
              <Details title="Срок действия полиса" items={policyItems} marginList="-5px" />
            ) : (
              <>
                <Details title="Период страхования" items={periodItems} marginList="-5px" />
                <Details title="Сумма страхования" items={sumItem} marginList="-5px" />
                <Details
                  title={isHouse ? 'Взнос по страховому полису' : 'Ежегодный платеж'}
                  items={contributionItem}
                  marginList="-5px"
                />
              </>
            )}
          </AppBar>
          <Box className="wrapper-agreement">
            <Details
              title="Данные для расчета стоимости страхования"
              items={
                isFlat
                  ? COST_FLAT_ITEMS
                  : isCargo
                    ? CARGO_ITEMS
                    : isСonstructionWork
                      ? COST_RISKS_ITEMS
                      : costInsuranceItems
              }
              marginTitle="10px"
            />
            <Details
              title="Данные пользователя"
              items={USER_ITEMS}
              marginTitle="10px"
              isAviation={
                isAviation && (
                  <ListItem className="listItem">
                    <ListItemText primary="Cтаж" />
                    <ListItemText primary="12 лет" />
                  </ListItem>
                )
              }
              isRisks={
                isRisks && (
                  <ListItem className="listItem">
                    <ListItemText primary="Должность" />
                    <ListItemText primary="Технический директор" />
                  </ListItem>
                )
              }
            />
            <Details title="Пacпортные данные" items={PASSPORT_ITEMS} marginTitle="10px" />
            {isRisks && (
              <>
                <Details title="Документ-основание" items={DOCUMENT_ITEMS} marginTitle="10px" />
                <Details title="Данные компании" items={COMPANY_ITEMS} marginTitle="10px" />
              </>
            )}
            <Details
              title={!isProperty ? 'Адрес регистрации' : isHouse ? 'Адрес дома' : 'Адрес квартиры'}
              items={ADDRESS_ITEMS}
              marginTitle="10px"
            />
            {isAviation && (
              <Details title="Данные воздушного судна" items={VESSEL_ITEMS} marginTitle="10px" />
            )}
            {isHouse && (
              <Details title="Программа страхования" items={PROGRAM_ITEMS} marginTitle="10px" />
            )}
            <Details title="Контактные данные" items={CONTACT_ITEMS} marginTitle="10px" />
            <Box m={2}>
              <Button variant="outlined" sx={{ marginRight: '10px' }}>
                Отклонить
              </Button>
              <ApproveAlication str={result.travelInsuranceId} />
            </Box>
          </Box>
        </Box>
      )}
    </Box>
  );
};
