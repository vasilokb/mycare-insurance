import type { Meta, StoryObj } from '@storybook/react';

import TimeToLeaveIcon from '@mui/icons-material/TimeToLeave';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';
import LocalAirportIcon from '@mui/icons-material/LocalAirport';
import GppMaybeSharpIcon from '@mui/icons-material/GppMaybeSharp';

import Tabs, { ITabProps } from './index';
import { useState } from 'react';

const tabs: ITabProps[] = [
  {
    icon: TimeToLeaveIcon,
    title: 'Авто',
    to: 'auto',
  },
  {
    icon: HealthAndSafetyIcon,
    title: 'Здоровье',
    to: 'dms',
  },
  {
    icon: MapsHomeWorkIcon,
    title: 'Недвижимость',
    to: 'property',
  },
  {
    icon: LocalAirportIcon,
    title: 'Путешествия',
    to: 'travel',
  },
  {
    icon: GppMaybeSharpIcon,
    title: 'Риски',
    to: 'risks',
  },
];

const meta = {
  component: Tabs,
  title: 'Components/Tabs',
  parameters: { layout: 'centered' },
  tags: ['autodocs'],
  render: (args) => {
    // eslint-disable-next-line react-hooks/rules-of-hooks
    const [tab, setTab] = useState(args.activeTab);
    return <Tabs {...args} setActiveTab={setTab} activeTab={tab} />;
  },
} satisfies Meta<typeof Tabs>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {
    tabs,
    activeTab: 'auto',
    setActiveTab: () => {},
  },
};
