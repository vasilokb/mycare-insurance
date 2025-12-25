import CloseIcon from '@mui/icons-material/Close';
import { Box, ButtonBase } from '@mui/material';

type Props = {
  onClose: () => void;
  children: React.ReactNode;
};
export const ModalHeader = ({ onClose, children }: Props) => (
  <Box
    sx={{
      display: 'grid',
      placeItems: 'center',
      width: '100%',
      height: '100%',
    }}
  >
    <Box
      sx={{
        display: 'flex',
        flexDirection: 'column',
        bgcolor: 'background.paper',
        maxWidth: 'max(90%, 500px)',
        minHeight: '200px',
        paddingY: '1rem',
        paddingX: '1.5rem',
        borderRadius: '10px',
      }}
    >
      <header style={{ width: '100%', textAlign: 'right', marginBottom: '1rem' }}>
        <ButtonBase onClick={onClose} aria-label="Закрыть окно">
          <CloseIcon />
        </ButtonBase>
      </header>
      <main style={{ flexGrow: '1', display: 'flex', alignItems: 'center' }}>
        <div>{children}</div>
      </main>
    </Box>
  </Box>
);
