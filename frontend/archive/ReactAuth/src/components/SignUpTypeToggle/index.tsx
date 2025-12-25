import { FC } from 'react';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { setAuthType } from 'store/authSlice';
import { Toggle } from 'ui';

const options = [
  { label: 'Физическое лицо', value: 'user' },
  { label: 'Корпоративный клиент', value: 'legal' },
];

const SignUpTypeToggle: FC = () => {
  const { authType } = useTypedSelector((s) => s.auth);
  const dispatch = useTypedDispatch();

  const onChangeSignUpType = (type: string) => {
    dispatch(setAuthType(type));
  };
  return <Toggle options={options} setValue={onChangeSignUpType} value={authType} />;
};

export default SignUpTypeToggle;
