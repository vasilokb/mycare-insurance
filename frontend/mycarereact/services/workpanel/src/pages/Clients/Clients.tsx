import { FC, useMemo, useState } from 'react';
import { Box, Typography } from '@mui/material';
import KeyboardArrowDownOutlinedIcon from '@mui/icons-material/KeyboardArrowDownOutlined';
import ClientsHeader from '../../shared/components/ClientsHeader';
import ClientsTable from '../../shared/components/ClientsTable';
import ClientsFilterPanel from '../../widgets/ClientsFilterPanel';
import { Filters, TableRowData } from '../../shared/types/clients';
import { mockCards as initialMockCards } from '../../shared/utils/data/MockData/MockCards';
import { filterData, sortData } from '../../shared/utils/helpers/FilterClientsPage';
import { PAGINATION } from '@packages/shared/src/consts';
import AppPagination from '../../shared/ui/Pagination/AppPagination';

const Clients: FC = () => {
  const [filters, setFilters] = useState<Filters>({
    search: '',
    dateOfReg: 'Новые',
    status: 'Все',
  });
  const [selectedClients, setSelectedClients] = useState<string[]>([]);
  const [cards, setCards] = useState<TableRowData[]>(initialMockCards);
  const [pageSize] = useState<number>(PAGINATION.DEFAULT_PAGE_SIZE);
  const [currentPage, setCurrentPage] = useState<number>(1);

  const filteredAndSortedData: TableRowData[] = useMemo(() => {
    return sortData(filterData(cards, filters), filters.dateOfReg);
  }, [filters, cards]);

  const paginatedData = useMemo(() => {
    const startIndex = (currentPage - 1) * pageSize;
    return filteredAndSortedData.slice(startIndex, startIndex + pageSize);
  }, [filteredAndSortedData, currentPage, pageSize]);

  const totalPages = Math.ceil(filteredAndSortedData.length / pageSize);

  const handleFiltersChange = (newFilters: Filters) => {
    setFilters(newFilters);
    setCurrentPage(1);
  };

  const handleSelectAll = (selectAll: boolean) => {
    if (selectAll) {
      setSelectedClients(filteredAndSortedData.map((client) => String(client.id)));
    } else {
      setSelectedClients([]);
    }
  };

  const handleSelectClient = (id: string) => {
    setSelectedClients((prev) =>
      prev.includes(id) ? prev.filter((clientId) => clientId !== id) : [...prev, id]
    );
  };

  return (
    <Box mr='60px'>
      <ClientsHeader
        counter={cards.length}
        selectedClientsCount={selectedClients.length}
        onDeleteSelected={() => {
          setCards((prev) => prev.filter((client) => !selectedClients.includes(String(client.id))));
          setSelectedClients([]);
        }}
        onSelectAll={handleSelectAll}
        selectedClients={selectedClients}
        allClients={filteredAndSortedData}
      />
      <ClientsFilterPanel
        filters={filters}
        onFiltersChange={handleFiltersChange}
        selectedClients={selectedClients}
        selectedClientsCount={selectedClients.length}
        onDeleteSelected={() => {
          setCards((prev) => prev.filter((client) => !selectedClients.includes(String(client.id))));
          setSelectedClients([]);
        }}
        filteredClients={filteredAndSortedData}
        onSelectAll={handleSelectAll}
      />
      <ClientsTable
        selectedClients={selectedClients}
        onSelectClient={handleSelectClient}
        filteredAndSortedData={paginatedData}
      />

      <Box display='flex' justifyContent='space-between' alignItems='center' mt={4}>
        <Box display='flex' alignItems='center' gap={2}>
          <Box display='flex' alignItems='center' borderRadius='12px' px={2} py={1}>
            <Typography
              sx={{
                fontSize: '14px',
                color: '#606A7D',
                mr: 1,
              }}
            >
              Кол-во карточек
            </Typography>
            <Box
              display='flex'
              alignItems='center'
              justifyContent='space-between'
              gap={1}
              sx={{
                bgcolor: '#f3f3f5',
                border: '1px solid oklch(.902 .063 306.703)',
                padding: '7px 10.5px',
                borderRadius: '8px',
              }}
            >
              <Typography
                sx={{
                  fontWeight: 300,
                  font: 'Montserrat',
                  fontSize: '14px',
                }}
              >
                {pageSize}
              </Typography>
              <KeyboardArrowDownOutlinedIcon sx={{ color: '#A3A3A3', fontSize: 20 }} />
            </Box>
          </Box>
        </Box>
        <AppPagination
          currentPage={currentPage}
          totalPages={totalPages}
          onChange={setCurrentPage}
        />
        <Box width='200px' />
      </Box>
    </Box>
  );
};

export default Clients;
