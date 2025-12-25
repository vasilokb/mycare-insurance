import type { Meta, StoryObj } from '@storybook/react';

import Checkbox from './index';

import { useForm } from 'react-hook-form';
import Card from '../Card';

const meta = {
  component: Checkbox,
  title: 'Components/Checkbox',
  tags: ['autodocs'],
  parameters: {
    layout: 'centered',
  },
  args: {},
  render: function (args) {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const { control } = useForm({ defaultValues: { [args?.name]: args?.value } });
    return (
      <Card>
        <Checkbox {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof Checkbox>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    label: 'Выбери что-нибудь',
    name: 'confirmation',
    value: false,
  },
};
