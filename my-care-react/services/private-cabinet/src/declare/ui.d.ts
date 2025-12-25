declare module 'shared_ui/ui' {
  export const Card: React.FC<
    import('@mui/material').BoxProps<typeof import('framer-motion').motion.div> & {
      withScale?: boolean;
    }
  >;

  export interface ITabProps {
    title: string;
    to: string;
    icon: import('@mui/material/OverridableComponent').OverridableComponent<
      import('@mui/material').SvgIconTypeMap<object, 'svg'>
    > & { muiName: string };
  }
  export const Tabs: React.FC<{
    tabs: ITabProps[];
    activeTab: string;
    setActiveTab: React.Dispatch<React.SetStateAction<string>>;
  }>;

  export const Checkbox: React.FC<
    import('react-hook-form').UseControllerProps & {
      value: boolean;
      label: React.ReactNode;
      fontSize?: 'small' | 'medium';
      onChange?: (checked: boolean) => void;
      checked?: boolean;
    }
  >;

  export const DatePicker: React.FC<{
    controller: import('react-hook-form').UseControllerProps;
    picker?: import('@mui/x-date-pickers').DatePickerProps<Date>;
  }>;

  export interface IOption {
    value: number | string;
    label: React.ReactNode;
  }
  export const Toggle: React.FC<{
    value: number | string;
    setValue: (value: number | string) => void;
    options: IOption[];
    sx?: import('@mui/material').SxProps<import('@mui/material').Theme>;
    error?: import('react-hook-form').FieldError;
  }>;

  export const Input: React.FC<
    import('react-hook-form').UseControllerProps & {
      InputProps?:
        | Partial<import('@mui/material').FilledInputProps>
        | Partial<import('@mui/material').OutlinedInputProps>
        | Partial<import('@mui/material').InputProps>;
    }
  >;

  export const Loader: React.FC<{
    loading?: boolean;
    children?: React.ReactNode;
  }>;

  export const PasswordField: React.FC<
    import('react-hook-form').UseControllerProps & {
      info?: React.ReactNode;
    }
  >;

  export const PhoneNumberField: React.FC<import('react-hook-form').UseControllerProps>;
}

declare module 'shared_ui/providers' {
  export const MaterialProvider: React.FC<{ children: React.ReactNode }>;
  export const ModeProvider: React.FC<{ children: React.ReactNode }>;
  export type Theme = 'light' | 'dark';
  export const useThemeMode: () => Theme;
}
