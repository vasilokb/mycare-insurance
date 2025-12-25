import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import Input from './index';
import Card from '../Card';

const meta = {
  component: Input,
  title: 'Components/Input',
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
        <Input {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof Input>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    name: 'Фамилия',
  },
};

export const OnlyUpperCase: Story = {
  args: {
    name: 'Идентификационный номер',
    onlyUpperCase: true,
    max: 14,
  },
};
