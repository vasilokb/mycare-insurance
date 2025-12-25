import { FC, memo } from 'react';
import { Grid } from '@mui/material';

import { ITabProps, TabItem } from 'shared/ui';

interface IProps {
  tabs?: ITabProps[];
}

const WaysBlockList: FC<IProps> = ({ tabs }) => {
  return (
    <Grid container flexWrap="wrap" gap={2}>
      {tabs.map((tab) => (
        <TabItem key={tab.to} {...tab} />
      ))}
    </Grid>
  );
};

export default memo(WaysBlockList);
