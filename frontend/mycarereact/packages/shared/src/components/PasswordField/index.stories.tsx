import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import PasswordField from './index';
import Card from '../Card';

const meta = {
  component: PasswordField,
  title: 'Components/Password',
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
        <PasswordField {...args} control={control} />
      </Card>
    );
  },
} satisfies Meta<typeof PasswordField>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    name: 'password',
  },
};
