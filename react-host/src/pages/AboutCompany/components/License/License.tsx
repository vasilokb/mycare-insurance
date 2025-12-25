import React, { useEffect, useState } from 'react';
import PictureAsPdfIcon from '@mui/icons-material/PictureAsPdf';
import { Typography, IconButton, Divider, Box } from '@mui/material';
import pdf1 from '/public/docs/06_license_SI_2239_13.11.2017.pdf';
import pdf2 from '/public/docs/07_license_SL_2239_13.11.2017.pdf';
import styles from './styles.module.css';

interface License {
  id: number;
  text: string;
  link: string;
}

const licenses: License[] = [
  {
    id: 1,
    text: 'Лицензия СИ No 2239 от 13.11.2017 г. на осуществление добровольного имущественного страхования (применяется с 20.11.2017 г., без ограничения срока действия)',
    link: pdf1,
  },
  {
    id: 2,
    text: 'Лицензия СЛ No 2239 от 13.11.2017 г. на осуществление добровольного личного страхования, за исключением добровольного страхования жизни (применяется с 20.11.2017 г., без ограничения срока действия).',
    link: pdf2,
  },
];

export const formatBytes = (bytes: number, decimals = 2): string => {
  if (bytes === 0) return '0 Bytes';
  const k = 1024;
  const dm = decimals < 0 ? 0 : decimals;
  const sizes = ['Bytes', 'KB', 'MB', 'GB'];
  const i = Math.floor(Math.log(bytes) / Math.log(k));
  return parseFloat((bytes / Math.pow(k, i)).toFixed(dm)) + ' ' + sizes[i];
};

interface LicenseItemProps {
  license: License;
}

const LicenseItem: React.FC<LicenseItemProps> = ({ license }) => {
  const [fileSize, setFileSize] = useState<number | null>(null);

  useEffect(() => {
    const fetchFileSize = async () => {
      try {
        const response = await fetch(license.link, { method: 'HEAD' });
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
  }, [license.link]);

  return (
    <Box className={styles.licenseItem}>
      <Typography className={styles.licenseText}>{license.text}</Typography>
      <Box display="flex" alignItems="center" className={styles.licenseInfo}>
        <IconButton component="a" href={license.link} target="_blank" rel="noopener noreferrer">
          <PictureAsPdfIcon className={styles.licenseIcon} />
        </IconButton>
        <Typography variant="body2" color="textSecondary" className={styles.fileSizeText}>
          {fileSize !== null ? `PDF, ${formatBytes(fileSize)}` : 'Загрузка...'}
        </Typography>
      </Box>
    </Box>
  );
};

export const Licenses: React.FC = () => {
  return (
    <Box className={styles.container}>
      <Typography className={styles.header} variant="h5">
        Лицензии
      </Typography>
      {licenses.map((license, index) => (
        <React.Fragment key={license.id}>
          <LicenseItem license={license} />
          {index < licenses.length - 1 && <Divider className={styles.divider} />}
        </React.Fragment>
      ))}
    </Box>
  );
};
