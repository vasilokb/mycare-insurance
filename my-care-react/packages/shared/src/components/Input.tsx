import { FC, memo, ReactNode } from "react";
import { Grid2, TextField, TextFieldProps } from "@mui/material";
import {
  useController,
  UseControllerProps,
  useFormContext,
} from "react-hook-form";

import { FORM_FIELD_LABELS } from "../consts";
import InfoPopover from "./InfoPopover";

interface IProps extends UseControllerProps {
  slotProps?: TextFieldProps["slotProps"];
  info?: ReactNode;
  bg?: "box" | "default" | "paper";
}

const CommonTextField: FC<IProps> = ({ slotProps, info, ...props }) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController(props);
  const formContext = useFormContext();
  const label = FORM_FIELD_LABELS[props.name];

  if (isOptional && field.value === "" && formContext && invalid) {
    formContext.clearErrors(field.name);
  }

  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      {...field}
      sx={{ width: "100%" }}
      slotProps={{
        ...slotProps,
        input: info && {
          ...slotProps?.input,
          sx: { backgroundColor: `background.${props?.bg ?? "box"}` },
          endAdornment: info && (
            <Grid2 container alignItems="center" justifyContent="end">
              <InfoPopover info={info} />
            </Grid2>
          ),
        },
      }}
      label={label + (isOptional ? "" : "*")}
      variant="outlined"
    />
  );
};

export default memo(CommonTextField);
