import type { Meta, StoryObj } from '@storybook/react';

import { FormProvider, useForm } from 'react-hook-form';

import FilePicker from './index';
import Card from '../Card';

const meta = {
  component: FilePicker,
  title: 'Components/FilePicker',
  parameters: { layout: 'centered' },
  tags: ['autodocs'],
  render: (args) => {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const methods = useForm();
    return (
      <Card>
        <FormProvider {...methods}>
          <FilePicker {...args} />
        </FormProvider>
      </Card>
    );
  },
} satisfies Meta<typeof FilePicker>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    name: 'filepicker',
    label: 'Выберите файл',
  },
};
