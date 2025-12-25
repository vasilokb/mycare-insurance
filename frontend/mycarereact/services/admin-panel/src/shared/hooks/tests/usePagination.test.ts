import { act, renderHook } from '@testing-library/react';
import { usePagination } from '../usePagination';

// Мокаем window.scrollTo перед всеми тестами
beforeAll(() => {
  Object.defineProperty(window, 'scrollTo', {
    value: jest.fn(),
    writable: true,
  });
});

// Очищаем моки после каждого теста
afterEach(() => {
  jest.clearAllMocks();
});

describe('usePagination', () => {
  it('should initialize with default values', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100 }));

    expect(result.current.currentPage).toBe(1);
    expect(result.current.visibleCount).toBe(10);
    expect(result.current.totalPages).toBe(10);
    expect(result.current.canLoadMore).toBe(true);
    expect(result.current.nextPageStartIndex).toBe(0);
  });

  it('should accept custom initial values', () => {
    const { result } = renderHook(() =>
      usePagination({
        totalItems: 50,
        initialPage: 2,
        itemsPerPage: 5,
      })
    );

    expect(result.current.currentPage).toBe(2);
    expect(result.current.visibleCount).toBe(5);
    expect(result.current.totalPages).toBe(10);
    expect(result.current.nextPageStartIndex).toBe(5);
  });

  it('should change page correctly and call scrollTo', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100 }));

    act(() => {
      result.current.handlePageChange(3);
    });

    expect(result.current.currentPage).toBe(3);
    expect(result.current.visibleCount).toBe(10);
    expect(window.scrollTo).toHaveBeenCalledTimes(1);
    expect(window.scrollTo).toHaveBeenCalledWith(0, 0);
  });

  it('should not change page when invalid page provided', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100 }));

    // Попытка установить страницу меньше 1
    act(() => {
      result.current.handlePageChange(0);
    });
    expect(result.current.currentPage).toBe(1);

    // Попытка установить страницу больше максимальной
    act(() => {
      result.current.handlePageChange(11);
    });
    expect(result.current.currentPage).toBe(1);

    // Попытка установить текущую страницу
    act(() => {
      result.current.handlePageChange(1);
    });
    expect(result.current.currentPage).toBe(1);

    // scrollTo не должен вызываться для невалидных страниц
    expect(window.scrollTo).not.toHaveBeenCalled();
  });

  it('should handle load more correctly', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100 }));

    act(() => {
      result.current.handleLoadMore();
    });

    expect(result.current.visibleCount).toBe(20);
    expect(result.current.canLoadMore).toBe(true);
  });

  it('should not allow load more when all items are visible', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 15 }));

    act(() => {
      result.current.handleLoadMore();
    });

    expect(result.current.visibleCount).toBe(15);
    expect(result.current.canLoadMore).toBe(false);
  });

  it('should respect maximum load more limit of 50', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 1000, itemsPerPage: 30 }));

    act(() => {
      result.current.handleLoadMore();
    });

    expect(result.current.visibleCount).toBe(50);
    expect(result.current.canLoadMore).toBe(false);
  });

  it('should reset visibleCount when changing page', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100, itemsPerPage: 5 }));

    // Увеличиваем visibleCount на первой странице
    act(() => {
      result.current.handleLoadMore();
    });
    expect(result.current.visibleCount).toBe(10);

    // Меняем страницу
    act(() => {
      result.current.handlePageChange(2);
    });
    expect(result.current.visibleCount).toBe(5);
    expect(window.scrollTo).toHaveBeenCalledTimes(1);
  });

  it('should correctly calculate canLoadMore', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 25 }));

    // Первоначальное состояние
    expect(result.current.canLoadMore).toBe(true);

    // Загружаем первые 10 элементов
    act(() => {
      result.current.handleLoadMore();
    });
    expect(result.current.canLoadMore).toBe(true);

    // Загружаем оставшиеся 5 элементов (всего 25)
    act(() => {
      result.current.handleLoadMore();
    });
    expect(result.current.canLoadMore).toBe(false);
  });

  it('should calculate nextPageStartIndex correctly', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100, itemsPerPage: 7 }));

    // Первая страница
    expect(result.current.nextPageStartIndex).toBe(0);

    // Третья страница
    act(() => {
      result.current.handlePageChange(3);
    });
    expect(result.current.nextPageStartIndex).toBe(14); // (3-1)*7
  });

  it('should allow manual setting of visibleCount', () => {
    const { result } = renderHook(() => usePagination({ totalItems: 100 }));

    act(() => {
      result.current.setVisibleCount(15);
    });

    expect(result.current.visibleCount).toBe(15);
  });

  it('should update canLoadMore when totalItems changes', () => {
    const { result, rerender } = renderHook(({ totalItems }) => usePagination({ totalItems }), {
      initialProps: { totalItems: 100 },
    });

    expect(result.current.canLoadMore).toBe(true);

    // Меняем totalItems на количество меньше текущего visibleCount
    rerender({ totalItems: 5 });
    expect(result.current.canLoadMore).toBe(false);
  });
});
