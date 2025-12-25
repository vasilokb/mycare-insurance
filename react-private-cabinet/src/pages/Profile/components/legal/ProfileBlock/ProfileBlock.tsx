import type { FormType, LabelsUnion } from 'pages/Profile/types/consts';
import { type SyntheticEvent, useState, lazy, Suspense } from 'react';
import { ContextContactsProvider } from 'pages/Profile/context/ContextContactsProvider';
import { PlaceHolderBox } from '../../PlaceholderBox';

interface Props {
  data?: LabelsUnion;
  type: FormType;
}

const ProfileBlock = ({ data, type }: Props) => {
  const [isForm, setIsForm] = useState(Boolean(data));

  const handleOpenForm = (e: SyntheticEvent) => {
    e.preventDefault();
    setIsForm(true);
  };
  const handleCloseForm = (e: SyntheticEvent) => {
    e.preventDefault();
    setIsForm(false);
  };

  let Form: ReturnType<typeof lazy>;

  switch (type) {
    case 'legalPersonal': {
      Form = lazy(() => import('../forms/LegalPersonalForm'));

      break;
    }
    case 'document': {
      Form = lazy(() => import('../forms/DocumentForm'));
      break;
    }
    case 'company': {
      Form = lazy(() => import('../forms/CompanyForm'));
      break;
    }
    case 'basis': {
      Form = lazy(() => import('../forms/BasisForm'));
      break;
    }
    case 'address': {
      Form = lazy(() => import('../../user/forms/UserAddressForm'));
      break;
    }
    case 'contacts': {
      Form = lazy(() => import('../forms/ContactsForm'));
      break;
    }
    case 'userPersonal': {
      Form = lazy(() => import('../../user/forms/UserPersonalForm'));
    }
  }

  return isForm ? (
    <Suspense fallback={null}>
      {type === 'contacts' ? (
        <ContextContactsProvider>
          <Form data={data} onClose={handleCloseForm} />
        </ContextContactsProvider>
      ) : (
        <Form data={data} onClose={handleCloseForm} />
      )}
    </Suspense>
  ) : (
    <PlaceHolderBox label={type} onOpen={handleOpenForm} />
  );
};

export default ProfileBlock;
