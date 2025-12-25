# TODO: Add Settings Tab to User Profile

## Steps to Complete

- [ ] Update `getProfileTabs.ts`: Import SettingsIcon, add new tab object { icon: SettingsIcon, title: 'Настройки', to: 'settings' } at the end of profileTabs array.
- [ ] Create new component `UserSettingsInfo`: Create directory `services/private-cabinet/src/features/tabs/UserSettingsInfo/`, with `index.tsx` (similar to UserPersonalInfo but with login, password, status fields, always disabled), and `UserSettingsInfo.module.scss` (copy from UserPersonalInfo.module.scss).
- [ ] Update `features/tabs/index.ts`: Add import and export for UserSettingsInfo.
- [ ] Update `Profile.tsx`: Move activeTab state here, pass activeTab and setActiveTab to UserProfileTabs, conditionally render the edit button only if activeTab !== 'settings'.
- [ ] Update `UserProfileTabs.tsx`: Remove local activeTab state, receive activeTab and setActiveTab as props, add conditional rendering for activeTab === 'settings' to show UserSettingsInfo.
