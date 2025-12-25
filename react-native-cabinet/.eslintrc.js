module.exports = {
  root: true,
  extends: ['@react-native'],
  rules: {
    'react-native/no-inline-styles': 'off',
  },
  'prettier/prettier': [
    'warn',
    {
      plugins: ['prettier-plugin-tailwindcss'],
      tabWidth: 2,
      endOfLine: 'auto',
      printWidth: 90,
      useTabs: false,
      semi: true,
      singleQuote: true,
      jsxSingleQuote: true,
      quoteProps: 'as-needed',
      trailingComma: 'es5',
      bracketSpacing: true,
      bracketSameLine: false,
      arrowParents: 'always',
      embeddedLanguageFormatting: 'auto',
      parser: 'typescript',
    },
  ],
};
