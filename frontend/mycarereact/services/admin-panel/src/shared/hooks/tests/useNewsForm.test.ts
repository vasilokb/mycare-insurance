import { renderHook } from '@testing-library/react';
import { useNewsForm } from '../useNewsForm';
import { schemeDraft } from 'pages/News/components/Drafts/schemeDraft';
import { INews } from '@packages/shared/src/entities/info';

describe('useNewsForm', () => {
  it('should initialize form with empty values when no initialData provided', () => {
    const { result } = renderHook(() => useNewsForm(null));

    expect(result.current.getValues()).toEqual({
      title: '',
      text: '',
      publication_datetime: expect.any(Date),
      file: null,
    });
  });

  it('should initialize form with initialData values when provided', () => {
    const mockDate = new Date('2023-01-01');
    const initialData: INews = {
      newsId: '1',
      title: 'Test Title',
      text: 'Test Content',
      publicationDatetime: mockDate.toISOString(),
      file: 'test-file.jpg',
      status: 'DRAFTED',
    };

    const { result } = renderHook(() => useNewsForm(initialData));

    expect(result.current.getValues()).toEqual({
      title: 'Test Title',
      text: 'Test Content',
      publication_datetime: mockDate,
      file: 'test-file.jpg',
    });
  });

  it('should initialize form with current date when publicationDatetime not provided', () => {
    const beforeRender = Date.now();
    const { result } = renderHook(() => useNewsForm(null));
    const afterRender = Date.now();

    const formDate = result.current.getValues().publication_datetime.getTime();
    expect(formDate).toBeGreaterThanOrEqual(beforeRender);
    expect(formDate).toBeLessThanOrEqual(afterRender);
  });
});

describe('schemeDraft validation', () => {
  describe('title validation', () => {
    it('should validate correct title', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title 123',
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(true);
    });

    it('should reject title shorter than 6 characters', () => {
      const result = schemeDraft.safeParse({
        title: 'Short',
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Недостаточное количество символов');
      }
    });

    it('should reject title longer than 100 characters', () => {
      const longTitle = 'a'.repeat(101);
      const result = schemeDraft.safeParse({
        title: longTitle,
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Количество символов больше 100');
      }
    });

    it('should reject title with invalid characters', () => {
      const result = schemeDraft.safeParse({
        title: 'Invalid #$%^ title',
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe(
          'Допустимы только буквы (а-яА-Я, a-zA-Z), цифры (0-9) и символы ?!@$%*-., пробел'
        );
      }
    });

    it('should reject title with only spaces', () => {
      const result = schemeDraft.safeParse({
        title: '      ',
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe(
          'Недостаточное количество символов (после удаления пробелов)'
        );
      }
    });
  });

  describe('text validation', () => {
    it('should validate correct text', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content with enough length',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(true);
    });

    it('should reject text shorter than 6 characters', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Short',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Недостаточное количество символов');
      }
    });

    it('should reject text longer than 2000 characters', () => {
      const longText = 'a'.repeat(2001);
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: longText,
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Количество символов больше 2000');
      }
    });
  });

  describe('publication_datetime validation', () => {
    it('should validate correct date', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(Date.now() - 1000),
      });
      expect(result.success).toBe(true);
    });

    it('should reject future date', () => {
      const futureDate = new Date(Date.now() + 86400000);
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: futureDate,
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Дата не может быть в будущем');
      }
    });

    it('should reject invalid date', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: 'invalid-date',
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Некорректная дата');
      }
    });
  });

  describe('file validation', () => {
    it('should validate when no file provided', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(),
      });
      expect(result.success).toBe(true);
    });

    it('should validate when file is a string (existing file)', () => {
      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(),
        file: 'existing-file.jpg',
      });
      expect(result.success).toBe(true);
    });

    it('should validate correct file type and size', () => {
      const mockFile = new File(['content'], 'test.jpg', { type: 'image/jpeg' });
      Object.defineProperty(mockFile, 'size', { value: 5 * 1024 * 1024 });

      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(),
        file: mockFile,
      });
      expect(result.success).toBe(true);
    });

    it('should reject file larger than MAX_FILE_SIZE', () => {
      const mockFile = new File(['content'], 'test.jpg', { type: 'image/jpeg' });
      Object.defineProperty(mockFile, 'size', { value: 11 * 1024 * 1024 });

      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(),
        file: mockFile,
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toBe('Размер файла больше допустимого');
      }
    });

    it('should reject file with invalid type', () => {
      const mockFile = new File(['content'], 'test.exe', { type: 'application/exe' });

      const result = schemeDraft.safeParse({
        title: 'Valid Title',
        text: 'Valid content',
        publication_datetime: new Date(),
        file: mockFile,
      });
      expect(result.success).toBe(false);
      if (!result.success) {
        expect(result.error.issues[0].message).toMatch('Допустимые форматы:');
      }
    });
  });
});
