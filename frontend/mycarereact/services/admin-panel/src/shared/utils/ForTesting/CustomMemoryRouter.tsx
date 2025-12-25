import { FC } from 'react';
import { MemoryRouter, Route, Routes } from 'react-router-dom';

type Props = {
  children: React.ReactElement;
};

export const CustomMemoryRouter: FC<Props> = ({ children }) => {
  return (
    <MemoryRouter initialEntries={['/']}>
      {children}
      <Routes>
        <Route path='/' element={<p>home page</p>} />
        <Route path='test-page1' element={<p>test page1</p>} />
        <Route path='test-page2' element={<p>test page2</p>} />
      </Routes>
    </MemoryRouter>
  );
};
