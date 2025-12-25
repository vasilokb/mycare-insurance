import { useController } from 'react-hook-form';
import { Box, FormControl, FormControlLabel, Radio, RadioGroup, Typography } from '@mui/material';
import { AutoPropsWithOptions, PropsWithOptions } from 'shared/ui/FormFields/FormFields';
import styles from 'shared/ui/FormFields/FormFields.module.scss';

export const RadioGroupCarInsurance = (props: PropsWithOptions | AutoPropsWithOptions) => {
  const { field } = useController(props as PropsWithOptions);
  const options = props.options;

  if (Array.isArray(options)) {
    return (
      <FormControl>
        <RadioGroup
          className={styles.radioGroupFormControl}
          aria-labelledby='demo-row-radio-buttons-group-label'
          name={field.name}
          value={field.value ?? '12'}
          defaultValue={props.defaultValue}
          onChange={field.onChange}
        >
          {options.map(({ label, value }) => (
            <Box component='div' key={label}>
              <FormControlLabel value={label} control={<Radio color='secondary' />} label={label} />
              <Typography variant='caption' component='p'>
                {value}
              </Typography>
            </Box>
          ))}
        </RadioGroup>
      </FormControl>
    );
  }

  return null;
};
