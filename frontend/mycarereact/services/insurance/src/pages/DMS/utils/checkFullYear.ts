export function checkFullYear(dateOfBirth: Date, currentDate = new Date()) {
  let differenceInYears = currentDate.getFullYear() - dateOfBirth.getFullYear();
  if (
    currentDate.getMonth() < dateOfBirth.getMonth() ||
    (currentDate.getMonth() === dateOfBirth.getMonth() &&
      currentDate.getDate() < dateOfBirth.getDate())
  ) {
    differenceInYears--;
  }

  return differenceInYears;
}
