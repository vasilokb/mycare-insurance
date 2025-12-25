import tailwindcss from 'tailwindcss';
import postcssPresetEnv from 'postcss-preset-env';

export default {
  syntax: 'postcss-scss',
  parser: 'postcss-scss',
  plugins: [postcssPresetEnv, tailwindcss],
};
