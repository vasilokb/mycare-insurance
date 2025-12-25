export interface VacancyData {
  id: string;
  title: string;
  short_description: string;
  salary: string;
  tasks: string;
  offers: string;
  requirements: string;
  publication_date: string;
  contact: {
    first_name: string;
    last_name: string;
    phone_number: string;
    email: string;
    telegram: string;
  };
}
