import React, { useEffect, useState } from 'react';
import PictureAsPdfIcon from '@mui/icons-material/PictureAsPdf';
import { Typography, IconButton, Divider, Box } from '@mui/material';
import { formatBytes } from '../License/License';
import pdf3 from '/public/docs/b1de5d02b2f31662ee37a8916b7b4cbb.pdf';
import pdf4 from '/public/docs/personal_data_policy.pdf';
import styles from './styles.module.css';

interface Document {
  id: number;
  text: string;
  link: string;
}

const documents: Document[] = [
  {
    id: 1,
    text: 'Обеспечение защиты конфиденциальной информации при осуществлении страховой деятельности.',
    link: pdf3,
  },
  {
    id: 2,
    text: 'Политика в отношении обработки персональных данных.',
    link: pdf4,
  },
];

interface DocumentItemProps {
  document: Document;
}

const DocumentItem: React.FC<DocumentItemProps> = ({ document }) => {
  const [fileSize, setFileSize] = useState<number | null>(null);

  useEffect(() => {
    const fetchFileSize = async () => {
      try {
        const response = await fetch(document.link, { method: 'HEAD' });
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        const contentLength = response.headers.get('Content-Length');
        if (contentLength !== null) {
          setFileSize(parseInt(contentLength, 10));
        }
      } catch {
        // Handle error
      }
    };
    fetchFileSize();
  }, [document.link]);

  return (
    <Box className={styles.documentItem}>
      <Typography className={styles.documentText}>{document.text}</Typography>
      <Box display="flex" alignItems="center" className={styles.documentInfo}>
        <IconButton component="a" href={document.link} target="_blank" rel="noopener noreferrer">
          <PictureAsPdfIcon className={styles.documentIcon} />
        </IconButton>
        <Typography variant="body2" color="textSecondary" className={styles.fileSizeText}>
          {fileSize !== null ? `PDF, ${formatBytes(fileSize)}` : 'Загрузка...'}
        </Typography>
      </Box>
    </Box>
  );
};

export const OtherDocuments: React.FC = () => {
  return (
    <Box className={styles.container}>
      <Typography className={styles.header} variant="h5">
        Другие документы
      </Typography>
      {documents.map((document, index) => (
        <React.Fragment key={document.id}>
          <DocumentItem document={document} />
          {index < documents.length - 1 && <Divider className={styles.divider} />}
        </React.Fragment>
      ))}
    </Box>
  );
};
