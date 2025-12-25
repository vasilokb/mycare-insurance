import { Box, Typography, Button } from '@mui/material';
import React from 'react';
import AddIcon from '@mui/icons-material/Add';
import DeleteOutlineIcon from '@mui/icons-material/DeleteOutline';
import { TableRowData } from 'shared/types';

interface ClientsHeaderProps {
  counter?: number;
  selectedClientsCount: number;
  onDeleteSelected: () => void;
  onSelectAll: (selectAll: boolean) => void;
  selectedClients: string[];
  allClients: TableRowData[];
}

const ClientsHeader: React.FC<ClientsHeaderProps> = ({
  counter = 0,
  selectedClientsCount,
  onDeleteSelected,
}) => {
  return (
    <Box display='flex' alignItems='center' mb={2}>
      <Typography component='h1' fontSize={48} display='flex' alignItems='center'>
        Клиенты
        <Box
          ml={2}
          px={2.2}
          py={0.5}
          bgcolor='white'
          borderRadius='12px'
          boxShadow='0px 2px 8px 0px #E5E7EB40'
          fontSize='28px'
          fontWeight={500}
          display='inline-flex'
          alignItems='center'
          height='40px'
        >
          {counter}
        </Box>
      </Typography>
      {selectedClientsCount > 0 && (
        <Box display='flex' alignItems='center' ml='auto' mr={2}>
          <Button
            variant='outlined'
            onClick={onDeleteSelected}
            sx={{
              borderRadius: '8px',
              height: '60px',
              boxShadow: 'none',
              fontSize: '20px',
              fontWeight: 500,
              textTransform: 'none',
              px: 3,
              borderColor: '#EF4444',
              color: '#EF4444',
              '&:hover': {
                borderColor: '#DC2626',
                color: '#DC2626',
                bgcolor: 'rgba(239, 68, 68, 0.04)',
              },
            }}
          >
            <DeleteOutlineIcon sx={{ mr: 1 }} />
            Удалить выбранные ({selectedClientsCount})
          </Button>
        </Box>
      )}
      <Button
        variant='contained'
        sx={{
          ml: selectedClientsCount > 0 ? 0 : 'auto',
          bgcolor: '#A259D9',
          '&:hover': {
            bgcolor: '#7C3AED',
          },
          borderRadius: '8px',
          height: '60px',
          boxShadow: 'none',
          fontSize: '20px',
          fontWeight: 500,
          textTransform: 'none',
          px: 3,
        }}
      >
        <AddIcon sx={{ mr: 1 }} />
        Добавить клиента
      </Button>
    </Box>
  );
};

export default ClientsHeader;
