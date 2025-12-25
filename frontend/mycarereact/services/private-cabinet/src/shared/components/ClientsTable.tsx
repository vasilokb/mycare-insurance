import {
  Box,
  Button,
  Paper,
  Table,
  TableContainer,
  Typography,
  Checkbox,
  FormControlLabel,
} from '@mui/material';
import { useNavigate } from 'react-router-dom';
import InfoOutlinedIcon from '@mui/icons-material/InfoOutlined';
import { ClientsTableProps } from 'shared/types';
import { getStatusColors } from 'shared/utils/helpers/statusConfig';
import TableHeaderClients from './ClientsTable/TableHeaderClients';
import TableBodyClients from './ClientsTable/TableBodyClients';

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
    <>
      {filteredAndSortedData.map((row) => (
        <Box display='flex' flexDirection='row' alignItems='center' mb={6} key={row.id}>
          <TableContainer
            component={Paper}
            sx={{
              borderRadius: '12px',
              boxShadow: '0px 4px 10px rgba(0,0,0,0.05)',
              overflow: 'hidden',
              position: 'relative',
              p: 2,
            }}
          >
            {/* плашка слева */}
            <Box
              sx={{
                position: 'absolute',
                left: 0,
                top: 0,
                bottom: 0,
                width: '6px',
                bgcolor: getStatusColors(row.status).stripeColor,
                borderTopLeftRadius: '12px',
                borderBottomLeftRadius: '12px',
              }}
            />

            <Table
              sx={{
                minWidth: 650,
                tableLayout: 'fixed',
                borderCollapse: 'separate',
                borderSpacing: 0,
                '& td, & th': {
                  border: '1px solid #E5E7EB',
                },
                '& th': {
                  fontWeight: 500,
                  fontSize: '14px',
                  color: '#6B7280',
                  textAlign: 'center',
                  borderTop: 'none',
                },
                '& td': {
                  fontSize: '15px',
                  textAlign: 'center',
                  overflow: 'hidden',
                  textOverflow: 'ellipsis',
                },
                '& thead th:first-of-type': { borderLeft: 'none', borderTop: 'none' },
                '& thead th:last-of-type': { borderRight: 'none', borderTop: 'none' },
                '& tbody td:first-of-type': { borderLeft: 'none' },
                '& tbody td:last-of-type': { borderRight: 'none' },
                '& tbody tr:last-of-type td': { borderBottom: 'none' },
              }}
            >
              <TableHeaderClients />
              <TableBodyClients row={row} />
            </Table>
          </TableContainer>
          <Box
            display='flex'
            flexDirection='column'
            gap={4}
            alignItems='center'
            justifyContent='center'
            ml={4}
          >
            <FormControlLabel
              value='end'
              control={
                <Checkbox
                  disableRipple
                  checked={selectedClients.includes(row.id.toString())}
                  onChange={() => onSelectClient(row.id.toString())}
                  sx={{
                    color: '#DFE2EB',
                    '& .MuiSvgIcon-root': {
                      width: '40px',
                      height: '40px',
                    },
                  }}
                />
              }
              label='Выбрать'
              labelPlacement='end'
              sx={{
                '.MuiFormControlLabel-label': {
                  fontSize: '20px',
                  fontWeight: 400,
                  color: '#606A7D',
                },
              }}
            />
            <Button
              variant='outlined'
              startIcon={
                <InfoOutlinedIcon
                  sx={{
                    minWidth: '35px',
                    minHeight: '35px',
                    '& path': {
                      strokeWidth: 0,
                      stroke: 'currentColor',
                    },
                  }}
                />
              }
              sx={{ width: '180px', height: '47px' }}
              onClick={() => navigate(`${row.id}`)}
            >
              Подробнее
            </Button>
          </Box>
        </Box>
      ))}
    </>
  );
};

export default ClientsTable;
