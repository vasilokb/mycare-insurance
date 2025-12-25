import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import Select from './index';
import Card from '../Card';

const meta = {
  component: Select,
  title: 'Components/Select',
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
        <Select {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof Select>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    options: [
      { label: 'Первый', value: 'one' },
      { label: 'Второй', value: 'two' },
    ],
    name: 'TestSelect',
    label: 'Для теста',
  },
};
