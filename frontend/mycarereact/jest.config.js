/** @type {import('jest').Config} */
module.exports = {
  preset: 'ts-jest',
  testEnvironment: 'jsdom',
  roots: ['<rootDir>/packages', '<rootDir>/services'],
  setupFilesAfterEnv: ['<rootDir>/jest.setup.ts'],
  moduleFileExtensions: ['ts', 'tsx', 'js', 'jsx'],
  moduleNameMapper: {
    '\\.(jpg|jpeg|png|gif|eot|otf|webp|svg|ttf|woff|woff2|mp4|webm|wav|mp3|m4a|aac|oga)$':
      '<rootDir>/mocks/filesMock.js',
    '^shared/(.*)$': '<rootDir>/services/private-cabinet/src/shared/$1',
    // '^shared/(.*)$': '<rootDir>/services/insurance/src/shared/$1',
    // '^shared/(.*)$': '<rootDir>/services/admin-panel/src/shared/$1',
    '^pages/(.*)$': '<rootDir>/services/admin-panel/src/pages/$1',
     '\\.(scss|css)$': 'identity-obj-proxy', 
  },
  transform: {
    '^.+\\.(ts|tsx)$': [
      'ts-jest',
      {
        tsconfig: '<rootDir>/packages/shared/tsconfig.json',
        diagnostics: false,
      },
    ],
  },
  transformIgnorePatterns: ['node_modules'],
  testMatch: ['**/?(*.)+(spec|test).[jt]s?(x)'],
};
