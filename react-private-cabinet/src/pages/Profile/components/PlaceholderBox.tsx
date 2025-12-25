import { Box, Typography } from '@mui/material';
import { Suspense, lazy, type SyntheticEvent } from 'react';
import type { FormType } from '../types/consts';

interface Props {
  label: FormType;
  onOpen: (e: SyntheticEvent) => void;
}

export const PlaceHolderBox = ({ label, onOpen }: Props) => {
  let Icon: ReturnType<typeof lazy>;
  let cyrillicLabel: string;
  switch (label) {
    case 'userPersonal':
    case 'legalPersonal': {
      Icon = lazy(() => import('@mui/icons-material/AccountCircle'));
      cyrillicLabel = 'Добавьте ваши личные данные';
      break;
    }
    case 'address': {
      Icon = lazy(() => import('@mui/icons-material/Home'));
      cyrillicLabel = 'Добавьте ваш адрес';
      break;
    }
    case 'basis': {
      Icon = lazy(() => import('@mui/icons-material/Description'));
      cyrillicLabel = 'Добавьте "документ - основание"';
      break;
    }
    case 'document': {
      Icon = lazy(() => import('@mui/icons-material/ContactPage'));
      cyrillicLabel = 'Добавьте паспортные данные';
      break;
    }
    case 'company': {
      Icon = lazy(() => import('@mui/icons-material/Home'));
      cyrillicLabel = 'Добавьте данные компании';
      break;
    }
    case 'contacts': {
      Icon = lazy(() => import('@mui/icons-material/AlternateEmail'));
      cyrillicLabel = 'Добавьте контакты';
      break;
    }

    default: {
      Icon = lazy(() => import('@mui/icons-material/Add'));
      cyrillicLabel = `Добавьте "${label}"`;
    }
  }

  return (
    <Box
      component="section"
      onClick={onOpen}
      sx={{
        width: '300px',
        height: '100px',
        border: '4px dotted',
        borderColor: 'primary.main',
        borderRadius: '10px',
        display: 'grid',
        placeItems: 'center',
        cursor: 'pointer',
      }}
    >
      <Suspense fallback={null}>
        <div style={{ textAlign: 'center' }}>
          <Icon color="primary" />
          <Typography sx={{ color: 'primary.main' }}>{cyrillicLabel}</Typography>
        </div>
      </Suspense>
    </Box>
  );
};
