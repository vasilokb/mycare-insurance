import { Box, Button, Paper, Typography, Grid, Chip } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import RemoveRedEyeOutlinedIcon from '@mui/icons-material/RemoveRedEyeOutlined';
import { ClientsTableProps } from '../types';
import { getStatusColors } from '../utils/helpers/statusConfig';
import TableBodyClients from './ClientsTable/TableBodyClients';
import React from 'react';
import { CustomCheckbox } from '../ui/Checkbox/CustomCheckbox';

const ClientsTable: React.FC<ClientsTableProps> = ({
  selectedClients,
  onSelectClient,
  filteredAndSortedData,
}) => {
  const navigate = useNavigate();

  if (filteredAndSortedData.length === 0) {
    return (
      <Box display='flex' justifyContent='center' alignItems='center' height='200px'>
        <Typography fontSize='26px' fontWeight='400'>
          Ничего не найдено
        </Typography>
      </Box>
    );
  }

  return (
    <Grid
      container
      spacing={3}
      sx={{
        mb: 4,
        gridTemplateColumns: {
          xs: '1fr',
          md: 'repeat(2, 1fr)',
          lg: 'repeat(3, 1fr)',
          xl: 'repeat(4, 1fr)',
        },
        display: 'grid',
        gap: '6px',
        fontSize: '0.875rem',
      }}
    >
      {filteredAndSortedData.map((row) => {
        const colors = getStatusColors(row.status);

        return (
          <Grid item key={row.id} sx={{ display: 'flex' }}>
            <Paper
              elevation={4}
              sx={{
                width: '100%',
                borderRadius: '18px',
                background: 'rgba(255,255,255,0.8)',
                backdropFilter: 'blur(4px)',
                p: '21px',
                boxShadow: '0 6px 24px rgba(20, 20, 40, 0.07)',
                border: 0,
                transition: 'box-shadow 0.2s',
                '&:hover': {
                  boxShadow: '0 12px 32px rgba(80,33,160,0.10)',
                },
                display: 'flex',
                flexDirection: 'column',
                fontSize: '0.875rem',
              }}
              className='group'
            >
              <Box display='flex' alignItems='center' justifyContent='space-between' mb={2}>
                <Box
                  sx={{
                    width: 16,
                    height: 16,
                    borderRadius: '50%',
                    bgcolor: colors.backgroundColor,
                    flexShrink: 0,
                  }}
                />
                <CustomCheckbox
                  disableRipple
                  checked={selectedClients.includes(row.id.toString())}
                  onChange={() => onSelectClient(row.id.toString())}
                />
              </Box>

              <TableBodyClients row={row} />
              <Box display='flex' alignItems='center' justifyContent='space-between'>
                <Chip
                  label={row.status}
                  sx={{
                    px: 1.2,
                    py: 0.6,
                    fontSize: 12,
                    bgcolor: colors.backgroundColor,
                    color: colors.textColor,
                    border: `1px solid ${colors.stripeColor}`,
                  }}
                />
                <Button
                  variant='outlined'
                  startIcon={
                    <RemoveRedEyeOutlinedIcon
                      sx={{
                        width: 22,
                        height: 22,
                      }}
                    />
                  }
                  sx={{
                    minWidth: 110,
                    height: 36,
                    opacity: 0,
                    transition: 'opacity 0.2s',
                    borderColor: 'purple.200',
                    color: 'primary.main',
                    fontSize: 14,
                    fontWeight: 500,
                    bgcolor: 'transparent',
                    '&:hover': {
                      bgcolor: 'purple.50',
                    },
                    '.group:hover &': { opacity: 1 },
                  }}
                  onClick={() => navigate(`${row.id}`)}
                >
                  Подробнее
                </Button>
              </Box>
            </Paper>
          </Grid>
        );
      })}
    </Grid>
  );
};

export default ClientsTable;
