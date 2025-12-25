import { FC, memo } from 'react';
import Typography from '@mui/material/Typography';

// # TODO дофига где эти стили подтягиваются из 1 места
import styles from 'entities/financialRisks/components/InfoBlock/InfoBlock.module.scss';

interface Props {
  title: string;
  value: string;
}

const InfoBlockFilledInput: FC<Props> = ({ title, value }) => {
  return (
    <Typography variant="body2" className={styles.infoText} component="div">
      {title} <br />
      <Typography
        ml={1}
        className={styles.MuiTypographyRoot}
        fontWeight="bold"
        variant="subtitle1"
        component="div"
        sx={{
          wordBreak: 'break-all',
          maxHeight: 88,
          overflowY: 'auto',
          scrollbarWidth: 'thin',
        }}
      >
        {typeof value === 'object' ? new Date(value).getFullYear() : value}
      </Typography>
    </Typography>
  );
};

export default memo(InfoBlockFilledInput);
