import React, { useRef, useState } from 'react';
import { Controller } from 'react-hook-form';
import { Button, Typography, Box, Paper } from '@mui/material';
import CloudUploadIcon from '@mui/icons-material/CloudUpload';
import DeleteForeverIcon from '@mui/icons-material/DeleteForever';
import { MAX_FILE_SIZE, ALLOWED_FILE_TYPES } from '../Drafts/schemeDraft';
import styles from './FileUploader.module.scss';

interface Props {
  name: string;
  label?: string;
}

export const FileUploader = ({ name }: Props) => {
  const fileInputRef = useRef<HTMLInputElement>(null);
  const [isDragActive, setIsDragActive] = useState(false);

  const handleButtonClick = () => {
    fileInputRef.current?.click();
  };
  const formatAllowedTypes = () => {
    return ALLOWED_FILE_TYPES.map((type) => {
      if (type.includes('/')) {
        const parts = type.split('/');
        if (parts[0] === 'image') {
          return parts[1].toUpperCase();
        } else if (parts[0] === 'application' || parts[0] === 'text') {
          if (type.includes('msword')) return 'DOC';
          if (type.includes('wordprocessingml')) return 'DOCX';
          return parts[1].toUpperCase();
        }
      }
      return type.toUpperCase();
    }).join(', ');
  };

  return (
    <Controller
      name={name}
      render={({ field: { onChange, value }, fieldState: { error } }) => {
        const isFileSelected = value && (value instanceof File || typeof value === 'string');
        const fileName =
          value instanceof File ? value.name : typeof value === 'string' ? value : '';

        const handleFileChange = (files: FileList | null) => {
          const file = files ? files[0] : null;
          onChange(file);
        };

        const handleDragOver = (event: React.DragEvent<HTMLDivElement>) => {
          event.preventDefault();
          setIsDragActive(true);
        };

        const handleDragLeave = () => {
          setIsDragActive(false);
        };

        const handleDrop = (event: React.DragEvent<HTMLDivElement>) => {
          event.preventDefault();
          setIsDragActive(false);
          handleFileChange(event.dataTransfer.files);
        };

        const handleClearFile = () => {
          onChange(null);
          if (fileInputRef.current) {
            fileInputRef.current.value = '';
          }
        };

        return (
          <Box sx={{ margin: '15px' }}>
            <input
              type='file'
              ref={fileInputRef}
              onChange={(e) => handleFileChange(e.target.files)}
              style={{ display: 'none' }}
              accept={ALLOWED_FILE_TYPES.join(',')}
            />

            {!isFileSelected ? (
              <Paper
                variant='outlined'
                className={`${styles.paper} ${isDragActive ? styles.active : ''}`}
                onDragOver={handleDragOver}
                onDragLeave={handleDragLeave}
                onDrop={handleDrop}
              >
                <Box>
                  <CloudUploadIcon color='action' sx={{ fontSize: 40 }} />
                  <Typography variant='body1' sx={{ mt: 1 }}>
                    Перетащите файл сюда
                  </Typography>
                  <Typography variant='caption' color='text.secondary'>
                    (Макс. {MAX_FILE_SIZE / (1024 * 1024)} МБ, {formatAllowedTypes()})
                  </Typography>
                </Box>
              </Paper>
            ) : (
              <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'center', gap: 1 }}>
                <Typography variant='body1'>{fileName}</Typography>
                <Button
                  variant='text'
                  color='error'
                  size='small'
                  startIcon={<DeleteForeverIcon />}
                  onClick={(e) => {
                    e.stopPropagation();
                    handleClearFile();
                  }}
                >
                  Удалить
                </Button>
              </Box>
            )}

            {!isFileSelected && (
              <Button
                variant='contained'
                startIcon={<CloudUploadIcon />}
                onClick={handleButtonClick}
                sx={{ mt: 2 }}
              >
                Прикрепить файл
              </Button>
            )}

            {error && (
              <Typography variant='caption' color='error' sx={{ mt: 1, display: 'block' }}>
                {error.message}
              </Typography>
            )}
          </Box>
        );
      }}
    />
  );
};
