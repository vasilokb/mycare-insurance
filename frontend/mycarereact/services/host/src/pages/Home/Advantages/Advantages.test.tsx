import React from 'react';
import { render, screen } from '@testing-library/react';
import { Advantages } from './Advantages';
import { ThemeProvider, createTheme } from '@mui/material/styles';
import '@testing-library/jest-dom';

const theme = createTheme({
  palette: {
    background: {
      paper: '#fff',
      default: '#f6f6f7',
    },
  },
});

describe('Advantages Component', () => {
  const renderWithTheme = (component: React.ReactNode) => {
    return render(<ThemeProvider theme={theme}>{component}</ThemeProvider>);
  };

  test('renders main title "MY Care"', () => {
    renderWithTheme(<Advantages />);
    expect(screen.getByText('MY Care')).toBeInTheDocument();
  });

  test('renders "НАШЕ ОТЛИЧИЕ" section', () => {
    renderWithTheme(<Advantages />);
    expect(screen.getByText('НАШЕ ОТЛИЧИЕ')).toBeInTheDocument();
  });

  test('renders all 3 cards with correct content', () => {
    renderWithTheme(<Advantages />);

    expect(screen.getByText('Высокая надежность')).toBeInTheDocument();
    expect(screen.getByText('16 000 000 клиентов')).toBeInTheDocument();
    expect(screen.getByText('120 млрд рублей страховых выплат за 2023 год')).toBeInTheDocument();

    expect(screen.getByText(/Мы работаем с ведущими экспертами/i)).toBeInTheDocument();
    expect(screen.getByText(/доверяют нам/i)).toBeInTheDocument();
    expect(screen.getByText(/максимальную защиту и поддержку/i)).toBeInTheDocument();
  });

  test('renders button with text "Оставить заявку"', () => {
    renderWithTheme(<Advantages />);
    const button = screen.getByRole('button', { name: /Оставить заявку/i });
    expect(button).toBeInTheDocument();
    expect(button).toHaveClass('button_request');
  });
});
