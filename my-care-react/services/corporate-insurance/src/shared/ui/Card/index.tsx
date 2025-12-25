import { FC, memo, PropsWithChildren } from 'react';
import { Container, Grid, SxProps, Theme, Typography, TypographyOwnProps } from '@mui/material';

import s from './Card.module.scss';

interface IProps extends PropsWithChildren {
  title?: string;
  xs?: number;
  sx?: SxProps<Theme>;
  titleVariant?: TypographyOwnProps['variant'];
}

const Card: FC<IProps> = ({ children, title, xs = 6, sx, titleVariant = 'h6' }) => {
  return (
    <Grid item xs={xs} sx={sx}>
      <Container className={s.card}>
        {title && (
          <Typography variant={titleVariant} component="h6">
            {title}
          </Typography>
        )}
        {children}
      </Container>
    </Grid>
  );
};

export default memo(Card);
