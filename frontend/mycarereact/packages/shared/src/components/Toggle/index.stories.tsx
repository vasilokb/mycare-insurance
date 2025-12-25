import type { Meta, StoryObj } from '@storybook/react';

import Toggle from './index';
import { useState } from 'react';
import Card from '../Card';

const meta = {
  component: Toggle,
  title: 'Components/Toggle',
  tags: ['autodocs'],
  parameters: {
    layout: 'centered',
  },
  args: {},
  render: function (args) {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const [option, setOption] = useState(args?.options[0].value);
    return (
      <Card>
        <Toggle {...args} value={option} setValue={setOption} />
      </Card>
    );
  },
} satisfies Meta<typeof Toggle>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    options: [
      { label: 'Первый', value: 'one' },
      { label: 'Второй', value: 'two' },
    ],
    setValue: () => {},
    value: '',
  },
};
