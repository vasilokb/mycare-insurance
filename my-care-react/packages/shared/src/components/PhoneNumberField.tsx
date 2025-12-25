import { FC, memo, ReactNode } from "react";

import { Grid2, TextField } from "@mui/material";
import { useController, UseControllerProps } from "react-hook-form";
import ReactInputMask from "react-input-mask";

import SuccessMark from "./SuccessMark";
import InfoPopover from "./InfoPopover";

import { FORM_FIELD_LABELS } from "../consts";

interface IProps extends UseControllerProps {
  info?: ReactNode;
  bg?: "box" | "default" | "paper";
}

const PhoneNumberField: FC<IProps> = (props) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController({ ...props, rules: { ...props.rules, pattern: /[0-9]*/ } });
  const label = FORM_FIELD_LABELS[props.name];

  return (
    <ReactInputMask
      {...field}
      value={field.value as string}
      mask="+7(999)999-99-99"
      disabled={props?.disabled}
    >
      <TextField
        error={invalid}
        helperText={error?.message}
        type="text"
        disabled={props?.disabled}
        label={(label ?? "Номер телефона") + (isOptional ? "" : "*")}
        variant="outlined"
        sx={{ width: "100%" }}
        slotProps={{
          input: {
            sx: { backgroundColor: `background.${props?.bg ?? "box"}` },
            endAdornment: (
              <Grid2
                flexWrap="nowrap"
                alignItems="center"
                justifyContent="end"
                container
              >
                <SuccessMark isSuccess={!invalid && !!field.value} />
                {props?.info && <InfoPopover info={props?.info} />}
              </Grid2>
            ),
          },
        }}
      />
    </ReactInputMask>
  );
};

export default memo(PhoneNumberField);
