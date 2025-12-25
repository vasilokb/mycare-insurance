import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import RadioGroup from './index';
import Card from '../Card';

const meta = {
  component: RadioGroup,
  title: 'Components/RadioGroup',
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
        <RadioGroup {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof RadioGroup>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    options: [
      { label: 'Первый', value: 'one' },
      { label: 'Второй', value: 'two' },
    ],
    name: 'TestRadioGroup',
    label: 'Для теста',
    defaultValue: 'one',
  },
};
