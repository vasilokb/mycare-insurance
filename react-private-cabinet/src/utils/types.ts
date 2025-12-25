export function getEnumKeyByValue<T>(enumObj: T, value: T[keyof T]): string | null {
  return Object.keys(enumObj).find((key) => enumObj[key as keyof T] === value) || null;
}
