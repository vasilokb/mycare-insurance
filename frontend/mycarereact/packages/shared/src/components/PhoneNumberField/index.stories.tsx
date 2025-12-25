import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import PhoneField from './index';
import Card from '../Card';

const meta = {
  component: PhoneField,
  title: 'Components/Phone',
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
        <PhoneField {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof PhoneField>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    name: 'phoneNumber',
  },
};
