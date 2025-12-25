import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import DatePicker from './index';
import Card from '../Card';
import { Typography } from '@mui/material';

const meta = {
  component: DatePicker,
  title: 'Components/DatePicker',
  tags: ['autodocs'],
  parameters: {
    layout: 'centered',
  },
  args: {},
  render: function (args) {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const { control } = useForm();
    return (
      <Card>
        <Typography mb={1}>Выберите дату</Typography>
        <DatePicker {...args} controller={{ ...args?.controller, control }} />
      </Card>
    );
  },
} satisfies Meta<typeof DatePicker>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    controller: { name: 'expirationDate' },
    picker: {},
  },
};

export const DisableFuture: Story = {
  args: {
    controller: { name: 'expirationDate' },
    picker: { maxDate: new Date() },
  },
};

export const DisablePast: Story = {
  args: {
    controller: { name: 'expirationDate' },
    picker: { minDate: new Date() },
  },
};

export const OnlyYear: Story = {
  args: {
    controller: { name: 'expirationDate' },
    picker: { view: 'year', onChange: () => {} },
  },
};
