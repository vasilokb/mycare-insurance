import { FC, memo, ReactNode } from 'react';
import { Grid, Link, Paper, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';

interface IProps {
  data: unknown[];
  itemId?: string;
  title: string;
  renderItem: (item: unknown, inx: number) => ReactNode;
  to?: string;
  renderSize?: number;
}

const ListWithTitle: FC<IProps> = ({ data, title, to, itemId, renderSize = 3, renderItem }) => {
  const navigate = useNavigate();

  return (
    !!data &&
    data?.length > 0 && (
      <>
        <Grid container justifyContent="space-between" alignItems="center" gap={2}>
          <Grid item xs={5}>
            <Typography sx={{ mb: 1 }} variant="h4">
              {title}
            </Typography>
          </Grid>
          <Grid item xs={5}>
            <Link onClick={() => navigate(to, { replace: true })}>
              <Typography textAlign="right" sx={{ mb: 1 }} variant="h6">
                Посмотреть все
              </Typography>
            </Link>
          </Grid>
        </Grid>
        <Grid container flexWrap="wrap" gap={2} justifyContent="space-between" alignItems="center">
          {data.slice(0, renderSize)?.map((item, inx) => {
            const id = item[itemId as keyof typeof item];
            return (
              <Grid item key={id} onClick={() => navigate(to + '/' + id)}>
                <Paper sx={{ p: '12px 20px', backgroundColor: 'background.box' }}>
                  {renderItem(item, inx)}
                </Paper>
              </Grid>
            );
          })}
        </Grid>
      </>
    )
  );
};

export default memo(ListWithTitle);
