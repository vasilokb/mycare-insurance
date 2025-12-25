export const sortByDate = (
  a: { creationDate: string },
  b: { creationDate: string },
  order: 'NEW' | 'OLD'
) => {
  const dateA = new Date(a.creationDate);
  const dateB = new Date(b.creationDate);
  return order === 'NEW' ? dateB.getTime() - dateA.getTime() : dateA.getTime() - dateB.getTime();
};
