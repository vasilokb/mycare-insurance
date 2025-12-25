/** @type { import('@storybook/react').Preview } */

import { MaterialProvider, ModeProvider } from '../packages/shared/src/providers';

const preview = {
  parameters: {
    controls: {
      matchers: {
        color: /(background|color)$/i,
        date: /Date$/i,
      },
    },
  },
  decorators: [
    (Story, args) => (
      <ModeProvider>
        <MaterialProvider>
          <Story {...args} />
        </MaterialProvider>
      </ModeProvider>
    ),
  ],
};

export default preview;
