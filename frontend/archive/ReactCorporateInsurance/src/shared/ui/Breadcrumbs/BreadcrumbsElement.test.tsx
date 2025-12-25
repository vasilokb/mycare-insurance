import { render } from '@testing-library/react';
import { BreadcrumbsElement } from './BreadcrumbsElement';
import { CustomMemoryRouter } from 'shared/utils/ForTesting/CustomMemoryRouter';
import userEvent from '@testing-library/user-event';

const testLinks = [
  { text: 'home', to: '/' },
  { text: 'link2', to: 'test-page1' },
  { text: 'link3', to: 'test-page2' },
];

describe('Tests BreadcrumbsElement', () => {
  it('Должен отрендоить ссылки с названием и аттрибутом to, передаными из пропсов', () => {
    const { getByText } = render(
      <CustomMemoryRouter>
        <BreadcrumbsElement links={testLinks} />
      </CustomMemoryRouter>
    );

    for (const link of testLinks) {
      expect(getByText(link.text)).toBeInTheDocument();
    }
  });

  it('Должен переходить по страницам при нажатии на ссылки', async () => {
    const user = userEvent.setup();

    const { getByText } = render(
      <CustomMemoryRouter>
        <BreadcrumbsElement links={testLinks} />
      </CustomMemoryRouter>
    );

    expect(getByText('home page')).toBeInTheDocument();

    await user.click(getByText('link2'));

    expect(getByText('test page1')).toBeInTheDocument();

    await user.click(getByText('home'));

    expect(getByText('home page')).toBeInTheDocument();
  });
});
