import { Box, Typography, useTheme } from '@mui/material';
import styles from './Information.module.scss';
import classNames from 'classnames';

import DmsIcon from '/public/icons/medicine-chest.svg';
import ClinicIcon from '/public/icons/clinic.svg';
import DentistIcon from '/public/icons/doctor.svg';
import HospitalIcon from '/public/icons/electrocardiogram.svg';

export const Information = () => {
  const theme = useTheme();

  return (
    <div className={styles.information}>
      <Typography variant="h4" gutterBottom={true}>
        Что такое ДМС?
      </Typography>
      <Typography variant="subtitle1" gutterBottom={true}>
        ДМС или Добровольное медицинское страхование - это страховая программа, позволяющая
        обеспечить более высокий уровень медицинской помощи себе и близким: обслуживаться в
        современных клиниках, не терять время в очередях и быть уверенным в качестве
        профессиональной помощи.
      </Typography>
      <div className={styles.container}>
        <Box
          bgcolor={theme.palette.background.paper}
          className={classNames(styles.item, styles.item1)}
        >
          <Typography variant="h4" gutterBottom={true}>
            Что покрывает полис
          </Typography>
          <Typography variant="body1" gutterBottom={true}>
            Объем медицинских услуг выбирается индивидуально: по умолчанию в полис входит
            Поликлиника, Помощь на дому, Стационар, а Стоматологию Вы можете добавить по желанию
          </Typography>
          <DmsIcon className={styles.icon} />
        </Box>
        <Box
          bgcolor={theme.palette.background.paper}
          className={classNames(styles.item, styles.item2)}
        >
          <div>
            <Typography variant="h4" gutterBottom={true}>
              Поликлиника
            </Typography>
            <Typography variant="body1" gutterBottom={true}>
              Очные приемы терапевта, педиатра и узких специалистов, анализы и исследования, вызов
              врача на дом
            </Typography>
          </div>
          <ClinicIcon className={styles.icon} />
        </Box>
        <Box
          bgcolor={theme.palette.background.paper}
          className={classNames(styles.item, styles.item3)}
        >
          <div>
            <Typography variant="h4" gutterBottom={true}>
              Стоматология
            </Typography>
            <Typography variant="body1" gutterBottom={true}>
              Осмотры терапевта и хирурга, лечение кариеса, пульпита, травм челюсти и других
              заболеваний
            </Typography>
            <DentistIcon className={classNames(styles.smallIcon, styles.cornerIcon)} />
          </div>
        </Box>

        <Box
          bgcolor={theme.palette.background.paper}
          className={classNames(styles.item, styles.item4)}
        >
          <div>
            <Typography variant="h4" gutterBottom={true}>
              Стационар
            </Typography>
            <Typography variant="body1" gutterBottom={true}>
              Лечение в стационаре по экстренным показаниям, а также выезд скорой с доставкой в
              больницу
            </Typography>
            <HospitalIcon className={classNames(styles.smallIcon, styles.cornerIcon)} />
          </div>
        </Box>
      </div>
    </div>
  );
};
