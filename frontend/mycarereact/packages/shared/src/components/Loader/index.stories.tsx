import type { Meta, StoryObj } from '@storybook/react';

import Loader from './index';
import { Typography } from '@mui/material';

const meta = {
  component: Loader,
  title: 'Components/Loader',
  tags: ['autodocs'],
  args: {
    loading: true,
  },
} satisfies Meta<typeof Loader>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {};

export const CustomText: Story = {
  args: {
    children: <Typography>Доставляем почтой России</Typography>,
  },
};
