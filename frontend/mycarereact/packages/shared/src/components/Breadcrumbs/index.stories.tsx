import type { Meta, StoryObj } from '@storybook/react';

import Breadcrumbs from './index';
import { BrowserRouter, Route, Routes } from 'react-router-dom';
import Card from '../Card';

const meta = {
  component: Breadcrumbs,
  title: 'Components/Breadcrumbs',
  parameters: {
    layout: 'centered',
  },
  tags: ['autodocs'],
  render: (args) => {
    return (
      <BrowserRouter>
        <Routes>
          <Route
            element={
              <Card>
                <Breadcrumbs {...args} />
              </Card>
            }
            path='/*'
          />
        </Routes>
      </BrowserRouter>
    );
  },
} satisfies Meta<typeof Breadcrumbs>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    links: [
      { text: 'ДМС', to: '/dms' },
      { text: 'Оформление', to: '/dms/filling' },
    ],
  },
};
