export function getYearFromISOString(dateString: string): number {
  const date = new Date(dateString);
  return date.getUTCFullYear();
}
