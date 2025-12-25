export function truncate(str: string, maxLength = 20) {
  return str.length > maxLength ? str.slice(0, maxLength) : str;
}
