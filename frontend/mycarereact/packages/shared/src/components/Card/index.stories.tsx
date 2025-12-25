import type { Meta, StoryObj } from '@storybook/react';

import Card from './index';
import { Typography } from '@mui/material';

const meta = {
  component: Card,
  title: 'Components/Card',
  parameters: {
    // Optional parameter to center the component in the Canvas. More info: https://storybook.js.org/docs/configure/story-layout
    layout: 'centered',
  },
  // This component will have an automatically generated Autodocs entry: https://storybook.js.org/docs/writing-docs/autodocs
  tags: ['autodocs'],
} satisfies Meta<typeof Card>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    children: <Typography>Карточка с withScale=false</Typography>,
    withScale: false,
  },
};
export const WithScale: Story = {
  args: {
    children: <Typography>Карточка с withScale=true</Typography>,
    withScale: true,
  },
};
