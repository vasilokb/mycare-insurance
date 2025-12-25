import Typography from '@mui/material/Typography';
import styles from '../../../../FinancialRisks/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';

type Props = {
  title: string;
  value: string;
};
export const InfoBlockFilledInput = ({ title, value }: Props) => {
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
