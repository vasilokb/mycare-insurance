export type IFaqTag = 'AUTO' | 'PROPERTY' | 'DMS' | 'RISK' | 'TRAVEL';

export interface IFaqItem {
  question: string;
  answer: string;
  faqNumber: number;
  tag: IFaqTag;
}
