import type { Meta, StoryObj } from '@storybook/react';

import Skeleton from './index';

const meta = {
  component: Skeleton,
  title: 'Components/Skeleton',
  tags: ['autodocs'],
  args: {
    loading: true,
  },
} satisfies Meta<typeof Skeleton>;

export default meta;

type Story = StoryObj<typeof meta>;

const height = 100;
export const Default: Story = {
  args: {
    height,
  },
};

export const Circle: Story = {
  args: {
    height,
    width: height,
    sx: { borderRadius: '100%' },
  },
};
