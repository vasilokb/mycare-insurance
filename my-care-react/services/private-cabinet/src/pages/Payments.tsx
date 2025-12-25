import { Typography } from '@mui/material';
import { FC } from 'react';
import { ServicesTabs, WaysBlockList } from 'shared/components';
import { routes } from 'shared/routes';

import AddShoppingCartIcon from '@mui/icons-material/AddShoppingCart';

const Payments: FC = () => {
  return (
    <>
      <Typography variant="h4">Мои выплаты</Typography>
      <br />
      <ServicesTabs params="?onlyApproved=true" route="payments" />
      <br />
      <Typography variant="h4">Мои заявки</Typography>
      <br />
      <ServicesTabs route="payments" />
      <br />
      <Typography variant="h4">Быстрые действия</Typography>
      <br />
      <WaysBlockList
        tabs={[
          {
            title: 'Добавить платёж',
            to: routes.payments.addPayment,
            icon: AddShoppingCartIcon,
          },
        ]}
      />
    </>
  );
};

export default Payments;
