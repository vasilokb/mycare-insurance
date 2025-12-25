export const parseDate = (dateString: string): Date => {
  const [day, month, year] = dateString.split('.').map(Number);
  return new Date(year + 2000, month - 1, day);
};

export const filteredRow = (data, filters) => {
  data.filter((row) => {
    // Фильтр по поиску (поиск по всем текстовым полям)
    const searchMatch =
      !filters.search ||
      row.nameOfOrganization.toLowerCase().includes(filters.search.toLowerCase()) ||
      row.FioOfMember.toLowerCase().includes(filters.search.toLowerCase());

    // Фильтр по статусу
    // const statusMatch = filters.status === 'Все' || row.status === filters.status;

    return searchMatch;
    //  && statusMatch;
  });

  // Затем сортируем по дате
  //
};
export const processedRow = (filtered, filters) => {
  filtered.sort((a, b) => {
    const dateA = parseDate(a.dateOfReg);
    const dateB = parseDate(b.dateOfReg);

    if (filters.dateOfReg === 'Новые') {
      // DESC - от новых к старым
      return dateB.getTime() - dateA.getTime();
    } else if (filters.dateOfReg === 'Старые') {
      // ASC - от старых к новым
      return dateA.getTime() - dateB.getTime();
    }

    // Если 'Все' или другое значение - без сортировки
    return 0;
  });
};
