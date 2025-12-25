import { FC } from 'react';
import Skeleton from '@mui/material/Skeleton';
import Stack from '@mui/material/Stack';

import style from './PageSkeleton.module.scss';

export const PageSkeleton: FC = () => {
  return (
    <div>
      <Stack className={style.container} spacing={1}>
        <div className={style.TopMenu}>
          <div className={style.TopMenuLeftBlock}>
            <Skeleton variant='circular' width={40} height={40} />
            <Skeleton width='20%' height='30px' variant='rounded' sx={{ borderRadius: '10px' }} />
            <Skeleton width='30%' height='30px' variant='rounded' sx={{ borderRadius: '10px' }} />
          </div>

          <div className={style.TopMenuRightBlock}>
            <Skeleton width='20%' height='30px' variant='rounded' sx={{ borderRadius: '10px' }} />
            <Skeleton variant='circular' width={30} height={30} />
            <Skeleton width='30%' height='30px' variant='rounded' sx={{ borderRadius: '10px' }} />
            <Skeleton variant='circular' width={30} height={30} />
          </div>
        </div>
        <Skeleton
          component='div'
          variant='rounded'
          height='45px'
          sx={{ borderRadius: '20px', marginTop: '30px' }}
        />
        <div className={style.margins}>
          <Skeleton
            width='100%'
            height='400px'
            variant='rounded'
            sx={{ borderRadius: '10px', marginBottom: '40px', marginTop: '40px' }}
          />
        </div>
        <div className={style.wrapper}>
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
        </div>
        <Skeleton
          width='100%'
          height='250px'
          variant='rounded'
          sx={{ borderRadius: '10px', marginBottom: '40px' }}
        />
        <div className={style.wrapper}>
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
          <Skeleton width='100%' height='70px' variant='rounded' sx={{ borderRadius: '30px' }} />
        </div>
      </Stack>
    </div>
  );
};
