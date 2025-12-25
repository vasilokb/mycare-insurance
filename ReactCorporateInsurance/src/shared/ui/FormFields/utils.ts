import { FORM_FIELD_LABELS } from './const';

export const getLabel = (name: string, label: string) => {
  const typedName = name as keyof typeof FORM_FIELD_LABELS;
  const innerLabel = typedName in FORM_FIELD_LABELS ? FORM_FIELD_LABELS[typedName] : '';
  return label || innerLabel;
};
