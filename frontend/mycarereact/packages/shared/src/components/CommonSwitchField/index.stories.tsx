import type { Meta, StoryObj } from '@storybook/react';
import { useForm } from 'react-hook-form';

import Switch from './index';
import { useThemeMode } from '../../providers';
import Card from '../Card';

const meta = {
  component: Switch,
  title: 'Components/Switch',
  tags: ['autodocs'],
  parameters: {
    layout: 'centered',
  },
  args: {},
  render: function (args) {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const { control } = useForm();
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const { mode, toggleColorMode } = useThemeMode();

    const handleToggleSwitcher = (isDark?: boolean) => {
      toggleColorMode(isDark ? 'dark' : 'light');
    };

    return (
      <Card>
        <Switch
          {...args}
          control={control}
          onAfterChange={handleToggleSwitcher}
          label={`Тема: ${mode}`}
          defaultValue={mode === 'dark'}
        />
      </Card>
    );
  },
} satisfies Meta<typeof Switch>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    name: 'TestSelect',
  },
};
