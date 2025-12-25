import { TChildren } from '../../shared/types';

export const WorkPanel: React.FC<TChildren> = ({ children }: TChildren) => {
  return (
    <div>
      <div>Это work-panel</div>
      {children}
    </div>
  );
};
