import { Box, Typography } from '@mui/material';
import ArrowBackIosOutlinedIcon from '@mui/icons-material/ArrowBackIosOutlined';
import ArrowForwardIosOutlinedIcon from '@mui/icons-material/ArrowForwardIosOutlined';

interface Props {
  currentPage: number;
  totalPages: number;
  onChange: (page: number) => void;
}

const MAX_VISIBLE = 5;

const AppPagination: React.FC<Props> = ({ currentPage, totalPages, onChange }) => {
  const pages = Array.from({ length: Math.min(totalPages, MAX_VISIBLE) }, (_, i) => i + 1);

  return (
    <Box display='flex' justifyContent='center' mt={4}>
      <Box display='flex' alignItems='center' gap={1}>
        <Typography
          sx={{
            display: 'flex',
            gap: 1,
            alignItems: 'center',
            fontWeight: 500,
            fontSize: '18px',
            cursor: currentPage === 1 ? 'default' : 'pointer',
            opacity: currentPage === 1 ? 0.5 : 1,
          }}
          onClick={() => currentPage > 1 && onChange(currentPage - 1)}
        >
          <ArrowBackIosOutlinedIcon sx={{ fontSize: 14 }} /> Назад
        </Typography>

        {pages.map((page) => (
          <Typography
            key={page}
            width='31.5px'
            height='31.5px'
            display='flex'
            alignItems='center'
            justifyContent='center'
            sx={{
              borderRadius: '8px',
              cursor: 'pointer',
              fontSize: '0.875rem',
              fontWeight: currentPage === page ? 700 : 400,
              background: currentPage === page ? '#9710f8' : 'none',
              color: currentPage === page ? '#fff' : '#000',
            }}
            onClick={() => onChange(page)}
          >
            {page}
          </Typography>
        ))}

        {totalPages > MAX_VISIBLE && (
          <>
            <Typography sx={{ color: '#A259D9', fontSize: '18px' }}>…</Typography>
            <Typography
              sx={{
                cursor: 'pointer',
                fontSize: '18px',
                fontWeight: currentPage === totalPages ? 700 : 400,
                color: currentPage === totalPages ? '#A259D9' : '#606A7D',
              }}
              onClick={() => onChange(totalPages)}
            >
              {totalPages}
            </Typography>
          </>
        )}

        {/* Далее */}
        <Typography
          sx={{
            display: 'flex',
            gap: 1,
            alignItems: 'center',
            fontWeight: 500,
            fontSize: '18px',
            cursor: currentPage === totalPages ? 'default' : 'pointer',
            opacity: currentPage === totalPages ? 0.5 : 1,
          }}
          onClick={() => currentPage < totalPages && onChange(currentPage + 1)}
        >
          Далее <ArrowForwardIosOutlinedIcon sx={{ fontSize: 14 }} />
        </Typography>
      </Box>
    </Box>
  );
};

export default AppPagination;
