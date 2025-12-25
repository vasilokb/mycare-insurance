export function getTheme() {
  const value = localStorage.getItem('mode');
  if (value !== 'light' && value !== 'dark') {
    localStorage.setItem('mode', 'light');
    return 'light';
  }
  return value;
}

export const dispatchThemeEvent = () => {
  const currTheme = getTheme();
  const themeEvent = new CustomEvent('themeEvent', {
    detail: { newTheme: currTheme === 'light' ? 'dark' : 'light' },
  });

  document.dispatchEvent(themeEvent);
};
