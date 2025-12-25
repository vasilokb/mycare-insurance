import FavoriteBorderIcon from '@mui/icons-material/FavoriteBorder';
import FiberManualRecordIcon from '@mui/icons-material/FiberManualRecord';
import { Box, Button, Card, CardContent, Divider, Grid, Typography } from '@mui/material';
import { FC } from 'react';

import { DmsPolicy, DmsStatus } from 'shared/mocks/dmsPolicies';

const statusMeta: Record<DmsStatus, { label: string; color: string; border: string }> = {
  active: { label: 'Действует', color: '#1BB56D', border: '#16A55F' },
  expired: { label: 'Истек', color: '#6B7280', border: '#6B7280' },
  suspended: { label: 'Приостановлен', color: '#2D7CF6', border: '#2D7CF6' },
};

interface StatusHeaderProps {
  status: DmsStatus;
}

const StatusHeader: FC<StatusHeaderProps> = ({ status }) => {
  const meta = statusMeta[status];

  return (
    <Grid container justifyContent='space-between' alignItems='center' mb={1}>
      <Box display='flex' alignItems='center' gap={1}>
        <FiberManualRecordIcon sx={{ color: meta.color, fontSize: 14 }} />
        <Box
          sx={{
            backgroundColor: `${meta.color}1A`,
            color: meta.color,
            borderRadius: 12,
            px: 1.25,
            py: 0.5,
            fontWeight: 600,
            fontSize: 12,
            border: `1px solid ${meta.color}`,
          }}
        >
          {meta.label}
        </Box>
      </Box>
      <FavoriteBorderIcon sx={{ color: 'text.secondary' }} />
    </Grid>
  );
};

interface InfoRowProps {
  label: string;
  value: string;
}

const InfoRow: FC<InfoRowProps> = ({ label, value }) => (
  <Box display='flex' justifyContent='space-between' gap={2}>
    <Typography color='text.secondary' fontWeight={400}>
      {label}
    </Typography>
    <Typography textAlign='right' fontWeight={500}>
      {value}
    </Typography>
  </Box>
);

interface DmsCardProps {
  policy: DmsPolicy;
}

export const DmsCard: FC<DmsCardProps> = ({ policy }) => {
  const meta = statusMeta[policy.status];

  return (
    <Card
      sx={{
        flex: 1,
        minWidth: 320,
        borderRadius: 3,
        borderLeft: `4px solid ${meta.border}`,
        boxShadow: '0 10px 24px rgba(0, 0, 0, 0.08)',
      }}
    >
      <CardContent>
        <StatusHeader status={policy.status} />

        <Divider sx={{ mb: 2 }} />

        <Box display='grid' gap={1.5}>
          <InfoRow label='Номер полиса:' value={policy.policyNumber} />
          <InfoRow label='Программа страхования:' value={policy.program} />
          <InfoRow label='Застрахованное лицо:' value={policy.insuredPerson} />
          <InfoRow label='Страхователь:' value={policy.policyHolder} />
          <InfoRow label='Срок действия:' value={`${policy.validityStart} - ${policy.validityEnd}`} />
        </Box>

        <Button
          fullWidth
          variant='outlined'
          sx={{
            mt: 3,
            textTransform: 'none',
            borderColor: '#B48BFF',
            color: '#6C2BD9',
            '&:hover': { borderColor: '#6C2BD9', backgroundColor: 'rgba(108,43,217,0.06)' },
          }}
        >
          Подробнее
        </Button>
      </CardContent>
    </Card>
  );
};
