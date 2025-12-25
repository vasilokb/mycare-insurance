import { Box, Divider, Button, Typography } from '@mui/material';
import ClientsFilterPanel from 'widgets/ClientsFilterPanel';
import ClientsTable from 'shared/components/ClientsTable';
import ClientsHeader from 'shared/components/ClientsHeader';
import { useState, useMemo } from 'react';
import { Filters, TableRowData } from 'shared/types';
import { mockCards as initialMockCards } from 'shared/utils/data/MockData/MockCards';
import { filterData, sortData } from 'shared/utils/helpers/FilterClientsPage';
import { PAGINATION } from '@packages/shared/src/consts';

const Customers = () => {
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
    return sortData(filterData(cards, filters), filters.dateOfReg) as TableRowData[];
  }, [filters, cards]);

  const paginatedData = useMemo(() => {
    const startIndex = (currentPage - 1) * pageSize;
    return filteredAndSortedData.slice(startIndex, startIndex + pageSize);
  }, [filteredAndSortedData, currentPage, pageSize]);

  const totalPages = Math.ceil(filteredAndSortedData.length / pageSize);

  const handleFiltersChange = (newFilters: Filters) => {
    setFilters(newFilters);
    setCurrentPage(1); // reset to first page on filter change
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

  const handlePageChange = (page: number) => {
    setCurrentPage(page);
  };

  const handleShowMore = () => {
    if (currentPage < totalPages) {
      setCurrentPage(currentPage + 1);
    }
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
        filteredClients={filteredAndSortedData}
        onSelectAll={handleSelectAll}
      />
      <Divider sx={{ margin: '55px 0 45px -35px' }} />
      <ClientsTable
        filters={filters}
        selectedClients={selectedClients}
        onSelectClient={handleSelectClient}
        filteredAndSortedData={paginatedData}
        onSelectAll={handleSelectAll}
      />
      <Box display='flex' justifyContent='space-between' alignItems='center' mt={4}>
        <Box display='flex' alignItems='center' gap={2}>
          <Box
            display='flex'
            alignItems='center'
            bgcolor='#fff'
            borderRadius='12px'
            px={2}
            py={1}
            boxShadow='0px 2px 8px 0px #E5E7EB40'
            fontSize='18px'
            fontWeight={400}
            color='#606A7D'
          >
            <Typography sx={{ fontSize: '16px', color: '#606A7D', mr: 1 }}>
              Кол-во карточек
            </Typography>
            <Typography sx={{ fontSize: '20px', fontWeight: 500 }}>{pageSize}</Typography>
            <Box ml={1} color='#A3A3A3' fontSize='18px'>
              ▶
            </Box>
          </Box>
        </Box>
        <Box display='flex' flexDirection='column' alignItems='center'>
          <Button
            variant='contained'
            onClick={handleShowMore}
            disabled={currentPage >= totalPages}
            sx={{
              mb: 2,
              borderRadius: '8px',
              width: '200px',
              height: '40px',
              background: '#A259D9',
              color: '#fff',
              fontWeight: 500,
              fontSize: '16px',
              boxShadow: 'none',
              '&:hover': { background: '#7C3AED' },
            }}
          >
            Показать больше
          </Button>
          <Box display='flex' gap={1} alignItems='center'>
            <Typography
              sx={{
                color: '#A259D9',
                fontWeight: 500,
                fontSize: '18px',
                cursor: currentPage === 1 ? 'default' : 'pointer',
                opacity: currentPage === 1 ? 0.5 : 1,
                textDecoration: 'none',
                mr: 1,
              }}
              onClick={() => handlePageChange(Math.max(1, currentPage - 1))}
            >
              Назад
            </Typography>
            {Array.from(Array(totalPages).keys())
              .slice(0, 5)
              .map((pageIndex) => {
                const pageNum = pageIndex + 1;
                return (
                  <Typography
                    key={pageNum}
                    sx={{
                      color: pageNum === currentPage ? '#A259D9' : '#606A7D',
                      fontWeight: pageNum === currentPage ? 700 : 400,
                      fontSize: '18px',
                      textDecoration: pageNum === currentPage ? 'underline' : 'none',
                      cursor: 'pointer',
                      mx: 0.5,
                    }}
                    onClick={() => handlePageChange(pageNum)}
                  >
                    {pageNum}
                  </Typography>
                );
              })}
            {totalPages > 5 && (
              <>
                <Typography sx={{ color: '#A259D9', fontSize: '18px', mx: 0.5 }}>...</Typography>
                <Typography
                  sx={{
                    color: currentPage === totalPages ? '#A259D9' : '#606A7D',
                    fontWeight: currentPage === totalPages ? 700 : 400,
                    fontSize: '18px',
                    textDecoration: currentPage === totalPages ? 'underline' : 'none',
                    cursor: 'pointer',
                    mx: 0.5,
                  }}
                  onClick={() => handlePageChange(totalPages)}
                >
                  {totalPages}
                </Typography>
              </>
            )}
            <Typography
              sx={{
                color: '#A259D9',
                fontWeight: 500,
                fontSize: '18px',
                cursor: currentPage === totalPages ? 'default' : 'pointer',
                opacity: currentPage === totalPages ? 0.5 : 1,
                textDecoration: 'none',
                ml: 1,
              }}
              onClick={() => handlePageChange(Math.min(totalPages, currentPage + 1))}
            >
              Далее
            </Typography>
          </Box>
        </Box>
        <Box width='200px' /> {/* Placeholder for right alignment */}
      </Box>
    </Box>
  );
};

export default Customers;
