import type { Meta, StoryObj } from '@storybook/react';
import { fn } from '@storybook/test';

import TimeToLeaveIcon from '@mui/icons-material/TimeToLeave';
import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';
import LocalAirportIcon from '@mui/icons-material/LocalAirport';
import GppMaybeSharpIcon from '@mui/icons-material/GppMaybeSharp';


import { Tabs } from '../components';

// More on how to set up stories at: https://storybook.js.org/docs/writing-stories#default-export
const meta: Meta<typeof Tabs> = {
  title: 'Example/Tabs',
  component: Tabs,
  parameters: {
    // Optional parameter to center the component in the Canvas. More info: https://storybook.js.org/docs/configure/story-layout
    layout: 'centered',
  },
  // This component will have an automatically generated Autodocs entry: https://storybook.js.org/docs/writing-docs/autodocs
  tags: ['autodocs'],
  // More on argTypes: https://storybook.js.org/docs/api/argtypes
  argTypes: {
    
  },
  // Use `fn` to spy on the onClick arg, which will appear in the actions panel once invoked: https://storybook.js.org/docs/essentials/actions#action-args
  args: {  },
};

export default meta;
type Story = StoryObj<typeof Tabs>;

// More on writing stories with args: https://storybook.js.org/docs/writing-stories/args
export const Primary: Story = {
  args: {
    tabs: [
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
    ],
    activeRoute: 'dms',
    setActiveRoute: () => {}
  },
};

export const Profile: Story = {
  args: {
    tabs: [
      {
        icon: TimeToLeaveIcon,
        title: 'Личные данные',
        to: "Личные"
      },
      {
        icon: HealthAndSafetyIcon,
        title: 'Паспортные данные',
        to: 'Паспортные',
      },
      {
        icon: MapsHomeWorkIcon,
        title: 'Адрес',
        to: 'Адрес',
      },
      {
        icon: LocalAirportIcon,
        title: 'Контакты',
        to: 'Контакты',
      },
    ],
    activeRoute: 'Личные',
    setActiveRoute: () => {}
  },
};

