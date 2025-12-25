import { Box, Typography, Button, filledInputClasses } from '@mui/material';
import styles from './Vacancy.module.scss';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { useNavigate, useLocation } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { VacanciesList } from './components/VacanciesList/VacanciesList';
import {
  useDeleteVacancyMutation,
  useGetVacanciesByParamsQuery,
  IVacancy,
} from '@packages/shared/src/entities/info';
import { useCallback, useMemo, useState } from 'react';
import { CenteredMessage } from './components/CenteredMessage/CenteredMessage';
import { VacanciesToolbar } from './components/VacanciesToolbar/VacanciesToolbar';
import { DateSortOrder, StatusFilter } from './types/TypesVacancy';
import { PaginationController } from 'shared/ui/PaginationController/PaginationController';
import { apiUtils } from '@packages/shared/src/utils';

export const Vacancies = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const [searchTerm, setSearchTerm] = useState('');
  const [clientSideCurrentPage, setClientSideCurrentPage] = useState(0);
  const itemsPerPage = 10;

  const [isSelectionMode, setIsSelectionMode] = useState(false);
  const [selectedVacancyIds, setSelectedVacancyIds] = useState<string[]>([]);

  const queryParamsFromUrl = useMemo(() => {
    const params = apiUtils.parseQuery(location.search.substring(1));
    return {
      page: params.page ?? 0,
      size: params.size ?? itemsPerPage,
      sort: params.sort
        ? Array.isArray(params.sort)
          ? params.sort
          : [params.sort]
        : ['createdAt,DESC'],
      status: params.status ?? 'ALL',
    };
  }, [location.search]);

  const backendQueryParams = useMemo(() => {
    const newParams = { ...queryParamsFromUrl };
    if (searchTerm.length >= 3) {
      newParams.page = 0;
      newParams.size = 50;
    }
    if (newParams.status === 'ALL') {
      newParams.status = undefined;
    }
    return newParams;
  }, [queryParamsFromUrl, searchTerm]);

  const {
    data: vacanciesResponse,
    isLoading,
    isError,
    error,
    refetch,
  } = useGetVacanciesByParamsQuery(backendQueryParams);

  const rawVacanciesData: IVacancy[] = vacanciesResponse?.vacancyList || [];
  const totalElementsFromBackend: number = vacanciesResponse?.totalElementNumber || 0;

  const filteredVacanciesBySearch = useMemo(() => {
    if (searchTerm.length >= 3) {
      return rawVacanciesData.filter((vacancy) =>
        vacancy.title.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }
    return rawVacanciesData;
  }, [rawVacanciesData, searchTerm]);

  const displayedVacancies = useMemo(() => {
    if (searchTerm.length >= 3) {
      const start = clientSideCurrentPage * itemsPerPage;
      const end = start + itemsPerPage;
      return filteredVacanciesBySearch.slice(start, end);
    }
    return filteredVacanciesBySearch;
  }, [filteredVacanciesBySearch, searchTerm, clientSideCurrentPage, itemsPerPage]);

  const displayTotalElements =
    searchTerm.length >= 3 ? filteredVacanciesBySearch.length : totalElementsFromBackend;

  const [deleteVacancy] = useDeleteVacancyMutation();

  const updateUrlParams = useCallback(
    (newParams: Record<string, string | string[] | undefined>) => {
      const currentParams = apiUtils.parseQuery(location.search.substring(1));
      const updatedParams = { ...currentParams, ...newParams };

      const filteredParams: Partial<Record<string, string | string[]>> = {};
      for (const key in updatedParams) {
        const value = updatedParams[key];
        if (
          value !== undefined &&
          value !== null &&
          value !== '' &&
          !(Array.isArray(value) && value.length === 0)
        ) {
          if (key === 'status' && value === 'ALL') {
            continue;
          }
          if (key === 'title') {
            continue;
          }
          filteredParams[key] = value;
        }
      }

      if (filteredParams.sort && Array.isArray(filteredParams.sort)) {
        if (filteredParams.sort.length === 0 || filteredParams.sort[0] === 'none') {
          delete filteredParams.sort;
        } else {
          filteredParams.sort = filteredParams.sort.join(',');
        }
      } else if (filteredParams.sort === 'none') {
        delete (filteredParams as any).sort;
      }

      const queryString = apiUtils.formQuery(filteredParams);
      navigate({ search: queryString }, { replace: true });
    },
    [location.search, navigate]
  );

  const [searchErrorMessage, setSearchErrorMessage] = useState('');
  const handleSearchChange = useCallback((term: string) => {
    setSearchTerm(term);
    setClientSideCurrentPage(0);
    if (term.length > 0 && term.length < 3) {
      setSearchErrorMessage('Введите минимум 3 символа для поиска.');
    } else {
      setSearchErrorMessage('');
    }
  }, []);

  const handleSortDateChange = useCallback(
    (order: DateSortOrder) => {
      let sortParam: string[] = [];
      if (order === 'newest') {
        sortParam = ['createdAt,DESC'];
      } else if (order === 'oldest') {
        sortParam = ['createdAt,ASC'];
      }
      updateUrlParams({ sort: sortParam.length > 0 ? sortParam : undefined, page: 0 });
    },
    [updateUrlParams]
  );

  const handleStatusFilterChange = useCallback(
    (status: StatusFilter) => {
      updateUrlParams({ status: status === 'ALL' ? undefined : status, page: 0 });
      setClientSideCurrentPage(0);
    },
    [updateUrlParams]
  );

  const handleClearFilters = useCallback(() => {
    setSearchTerm('');
    setClientSideCurrentPage(0);
    updateUrlParams({ title: undefined, sort: ['createdAt,DESC'], status: undefined, page: 0 });
  }, [updateUrlParams]);

  const handleToggleSelectionMode = useCallback(() => {
    setIsSelectionMode((prev) => !prev);
    setSelectedVacancyIds([]);
  }, []);

  const handleVacancySelect = useCallback((id: string, isSelected: boolean) => {
    setSelectedVacancyIds((prevSelected) =>
      isSelected ? [...prevSelected, id] : prevSelected.filter((vacancyId) => vacancyId !== id)
    );
  }, []);

  const handleSelectAllVacancies = useCallback(
    (isSelected: boolean) => {
      if (isSelected) {
        setSelectedVacancyIds(displayedVacancies?.map((v) => v.vacancyId) || []);
      } else {
        setSelectedVacancyIds([]);
      }
    },
    [displayedVacancies]
  );

  const handleDeleteSingleVacancy = async (id: string) => {
    if (window.confirm('Вы уверены, что хотите удалить эту вакансию?')) {
      try {
        await deleteVacancy(id).unwrap();
        refetch();
      } catch (err) {
        console.error('Failed to delete vacancy:', err);
      }
    }
  };

  const handleDeleteSelectedVacancies = async () => {
    if (selectedVacancyIds.length === 0) {
      return;
    }
    if (
      window.confirm(
        `Вы уверены, что хотите удалить ${selectedVacancyIds.length} выбранных вакансий?`
      )
    ) {
      try {
        await deleteVacancy(selectedVacancyIds);
        setSelectedVacancyIds([]);
        setIsSelectionMode(false);
        refetch();
      } catch (error) {
        console.error('Failed to delete multiple vacancies:', error);
      }
    }
  };

  const handlePageChange = useCallback(
    (page: number) => {
      if (searchTerm.length >= 3) {
        setClientSideCurrentPage(page);
      } else {
        updateUrlParams({ page: page - 1 });
      }
    },
    [updateUrlParams, searchTerm]
  );

  const handleLoadMore = useCallback(() => {
    if (searchTerm.length >= 3) {
      setClientSideCurrentPage((prev) => prev + 1);
    } else {
      updateUrlParams({ size: (queryParamsFromUrl.size || itemsPerPage) + itemsPerPage });
    }
  }, [queryParamsFromUrl.size, updateUrlParams, searchTerm, itemsPerPage]);

  const areAllVacanciesSelected =
    selectedVacancyIds.length === (displayedVacancies?.length || 0) &&
    (displayedVacancies?.length || 0) > 0;

  const hasSelectedVacancies = selectedVacancyIds.length > 0;

  const toAddingVacancy = () => navigate(`${adminPanelRoutes.addingVacancy}`);

  const currentSortOrder: DateSortOrder = useMemo(() => {
    const currentSortParam = queryParamsFromUrl.sort;

    if (currentSortParam?.includes('createdAt,DESC')) {
      return 'newest';
    }
    if (currentSortParam?.includes('createdAt,ASC')) {
      return 'oldest';
    }

    return undefined;
  }, [queryParamsFromUrl.sort]);
  if (isError) {
    return (
      <AdminPanel>
        <CenteredMessage isError error={error} message='Ошибка при загрузке данных вакансий' />
      </AdminPanel>
    );
  }

  let mainContent;

  if (!isLoading && displayTotalElements === 0) {
    if (searchTerm.length >= 3) {
      mainContent = <CenteredMessage message='По вашему запросу ничего не найдено.' />;
    } else {
      mainContent = (
        <CenteredMessage
          message='Вакансий пока нет.'
          actionButton={
            <Button onClick={toAddingVacancy} variant='contained' sx={{ ml: 2 }}>
              Добавить вакансию
            </Button>
          }
        />
      );
    }
  } else if (!isLoading && displayedVacancies.length === 0) {
    mainContent = <CenteredMessage message='Нет вакансий для отображения на текущей странице.' />;
  } else if (isLoading) {
    mainContent = <CenteredMessage isLoading message='Загрузка вакансий' />;
  } else {
    mainContent = (
      <VacanciesList
        displayedData={displayedVacancies}
        isSelectionMode={isSelectionMode}
        selectedVacancyIds={selectedVacancyIds}
        onVacancySelect={handleVacancySelect}
        onDeleteVacancy={handleDeleteSingleVacancy}
        refetchVacancies={refetch}
      />
    );
  }

  const actualCurrentPage =
    searchTerm.length >= 3 ? clientSideCurrentPage : (queryParamsFromUrl.page || 0) + 1;
  const actualItemsPerPage = searchTerm.length >= 3 ? itemsPerPage : queryParamsFromUrl.size;
  return (
    <AdminPanel>
      <Box
        sx={{
          marginTop: '15px',
          bgcolor: 'background.paper',
          width: '100%',
          position: 'relative',
          height: '100vh',
        }}
      >
        <div className={styles.content}>
          <Typography variant='h4'>Вакансии</Typography>
          <br />
          <VacanciesToolbar
            searchErrorMessage={searchErrorMessage}
            onSearchChange={handleSearchChange}
            onSortDateChange={handleSortDateChange}
            onStatusFilterChange={handleStatusFilterChange}
            onClearFilters={handleClearFilters}
            onToggleSelectionMode={handleToggleSelectionMode}
            onDeleteSelected={handleDeleteSelectedVacancies}
            onSelectAll={handleSelectAllVacancies}
            isSelectionMode={isSelectionMode}
            areAllVacanciesSelected={areAllVacanciesSelected}
            hasSelectedVacancies={hasSelectedVacancies}
            currentSearchTerm={searchTerm}
            currentDateSortOrder={currentSortOrder}
            currentStatusFilter={queryParamsFromUrl.status as StatusFilter}
            selectedVacancyIds={selectedVacancyIds}
          />
          {mainContent}
        </div>
        <Box display='flex' justifyContent='center' mt='10px'>
          <PaginationController
            totalItems={searchTerm.length >= 3 ? displayedVacancies.length / 10 : 30}
            currentPage={actualCurrentPage}
            onPageChange={handlePageChange}
            onLoadMore={handleLoadMore}
            canLoadMore={
              actualCurrentPage * (actualItemsPerPage || 0) + (actualItemsPerPage || 0) <
              displayTotalElements
            }
            itemsPerPage={actualItemsPerPage}
          />
        </Box>
      </Box>
    </AdminPanel>
  );
};
