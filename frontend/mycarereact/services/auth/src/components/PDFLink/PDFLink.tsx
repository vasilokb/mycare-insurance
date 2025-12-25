import { FC, SyntheticEvent } from 'react';
import { Typography } from '@mui/material';

type PdfName = 'personalDataPolicy' | 'personalDataProcessingPolicy' | 'subscribeAgreement';

const pdfPaths: Record<PdfName, string> = {
  personalDataPolicy: '/pdf/personalDataPolicy.pdf',
  personalDataProcessingPolicy: '/pdf/personalDataProcessingPolicy.pdf',
  subscribeAgreement: '/pdf/subscribeAgreement.pdf',
};
interface IProps {
  pdfName: PdfName;
  children: React.ReactNode;
}
export const PdfLink: FC<IProps> = ({ pdfName, children }) => {
  const openPdf = (e: SyntheticEvent) => {
    e.preventDefault();
    e.stopPropagation();

    const pdfUrl: string = pdfPaths[pdfName];
    window.open(pdfUrl, '_blank', 'noopener,noreferrer');
  };

  return (
    <a onClick={openPdf} href='#'>
      <Typography fontSize='inherit' component='span' color='primary'>
        {children}
      </Typography>
    </a>
  );
};
