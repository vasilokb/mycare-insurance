import { Skeleton as MuiSkeleton, SkeletonProps } from '@mui/material';
import { FC, memo } from 'react';

export interface ISkeletonProps extends SkeletonProps {
  loading: boolean;
}

const Skeleton: FC<ISkeletonProps> = ({ loading, children, ...props }) => {
  return loading ? <MuiSkeleton {...props} animation='wave' /> : children;
};

export default memo(Skeleton);
