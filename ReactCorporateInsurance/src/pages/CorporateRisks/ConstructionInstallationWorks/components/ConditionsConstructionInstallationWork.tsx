import { Box, List, ListItem, ListItemText, Typography } from '@mui/material';
import styles from '../../../components/RiskTabs/TabElem.module.scss';

export const ConditionsConstructionInstallationWorks = () => {
  return (
    <Box component="div" sx={{ mt: 7 }}>
      <Box component="div" className={styles.itemBackground} sx={{ mb: 2 }}>
        <Box sx={{ mb: 2 }}>
          Страховая защита гарантирует застройщикам, заказчикам и потребителям благополучное
          завершение строительно-монтажных работ. Вы можете оформить полис страхования онлайн всего
          за несколько минут.
        </Box>
        <Typography variant="h6" component="h6">
          Для оформления страхования потребуется:
        </Typography>{' '}
        <List>
          <ListItem>
            <ListItemText>
              1. Выполнить расчет стоимости полиса и покрытия, заполнив параметры объекта
              страхования и выбрав покрываемый тип риска.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              2. Заполнить данные компании, вложить документы и отправить заявку на оформление
              полиса.
            </ListItemText>
          </ListItem>
          <ListItem>
            <ListItemText>
              3. После подтверждения данных менеджером договор страхования будет отправлен на
              e-mail, указанный при оформлении договора, для ознакомления и оплаты.
            </ListItemText>
          </ListItem>
        </List>
      </Box>
      <Box component="div" className={styles.itemBackground}>
        <Typography variant="h4" component="h4" sx={{ mb: 2 }}>
          Основные условия
        </Typography>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Объекты страхования
          </Typography>
          Незавершенное строительство(здание, строение, сооружение, строительство которого не
          завершено), стройплощадки (временные здания и сооружения, складские помещения,
          строительные леса, инженерные коммуникации), жилые здания (реконструкция), не жилые здания
          (реконструкция)
        </Box>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Страховое покрытие
          </Typography>{' '}
          устанавливается сумме стоимости объекта
        </Box>
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" component="h6">
            Срок действия договора страхования
          </Typography>{' '}
          1 год с возможностью пролонгации
        </Box>
        <Box>
          <Typography variant="h6" component="h6">
            Территория страхового покрытия
          </Typography>{' '}
          Москва, Санкт-Петербург, Екатеринбург, Нижний Новгород, Новосибирск, Ростов-на-Дону,
          Казань, Саратов, Самара, Челябинск, Красноярск, Хабаровск, Владивосток
        </Box>
      </Box>
    </Box>
  );
};
