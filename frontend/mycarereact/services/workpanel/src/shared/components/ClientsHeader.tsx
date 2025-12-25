import { Box, Typography, Button } from '@mui/material';
import React from 'react';
import AddIcon from '@mui/icons-material/Add';
import { TableRowData } from '../types/clients';

interface ClientsHeaderProps {
  counter?: number;
  selectedClientsCount: number;
  onDeleteSelected: () => void;
  onSelectAll: (selectAll: boolean) => void;
  selectedClients: string[];
  allClients: TableRowData[];
}

const ClientsHeader: React.FC<ClientsHeaderProps> = ({ counter = 0 }) => {
  return (
    <Box>
      <Box
        sx={{
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between',
          marginBottom: '28px',
        }}
      >
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 4 }}>
          <Box>
            <Box sx={{ display: 'flex', alignItems: 'center' }}>
              <Typography
                variant='h1'
                sx={{ fontSize: '26.25px', color: '#1F2937', marginRight: '14px' }}
              >
                Список ЮЛ
              </Typography>
              <Box
                sx={{
                  display: 'inline-flex',
                  alignItems: 'center',
                  bgcolor: '#F3E8FF',
                  color: 'oklch(.496 .265 301.924)',
                  border: '2px solid #E9D5FF',
                  borderRadius: '8px',
                  fontSize: '10.5px',
                  fontWeight: 500,
                  padding: '3.5px 10.5px',
                  fontFamily: '"Montserrat", sans-serif',
                }}
              >
                {counter} компаний
              </Box>
            </Box>
            <Typography
              sx={{
                color: '#64748B',
                mt: 1,
                fontSize: 16,
              }}
            >
              Управление прикрепленными юридическими лицами
            </Typography>
          </Box>
        </Box>
        <Button
          sx={{
            background: 'linear-gradient(90deg, #9333EA 0%, #6D28D9 100%)',
            color: '#fff',
            boxShadow: '0 4px 14px 0 #7C3AED33',
            '&:hover': {
              background: 'linear-gradient(90deg, #7C3AED 0%, #5B21B6 100%)',
              boxShadow: '0 8px 16px 0 #7C3AED44',
            },
            borderRadius: '8px',
            fontWeight: 500,
            fontSize: '12.25px',
            padding: '7px 10.5px',
            transition: 'all 0.2s',
          }}
        >
          <AddIcon sx={{ width: 20, height: 20, mr: 1 }} />
          Добавить ЮЛ
        </Button>
      </Box>
    </Box>
  );
};

export default ClientsHeader;
