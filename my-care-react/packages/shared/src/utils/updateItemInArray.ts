export function updateItemInArray<T>(fieldBy: keyof T, value: Partial<T>, array: T[]) {
  return [...array].map((item) =>
    item[fieldBy] === value[fieldBy] ? { ...item, ...value } : item
  );
}
