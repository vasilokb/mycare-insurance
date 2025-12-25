import { IUser } from 'entities/user';
import { EmployeesListItem } from '../EmployeesListItem/EmployeesListItem';

interface IProps {
  employees: IUser[];
}

export const EmployeesList = ({ employees }: IProps) => {
  return (
    <div
      style={{
        marginTop: '30px',
      }}
    >
      {employees.map((employee) => (
        <EmployeesListItem key={employee.phone} employee={employee} />
      ))}
    </div>
  );
};
