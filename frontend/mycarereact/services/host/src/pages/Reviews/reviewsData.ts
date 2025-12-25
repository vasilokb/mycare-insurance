export interface Review {
  id: number;
  user_name: string;
  is_individual: boolean;
  publication_date: string;
  rating: number;
  text: string;
  ins_response?: string;
}

export interface ReviewCardProps {
  rating: string;
  name: string;
  text: string;
}

export interface ReviewFormData {
  comment: string;
  rating: number | null;
}
