# Ma Care ReactNative App (Private Cabinet)

## _Node_

Установить nvm для удобства переключения между версиями ноды
https://stackoverflow.com/questions/25654234/why-isnt-node-version-manager-nvm-recognized-on-windows

#### В проекте используется: node `v20.12.1`

### Описание:

Просто личный кабинет

### Деплои:

Опишу чуть позже как скачать приложение

# Getting Started

> **Note**: Make sure you have completed the [Set Up Your Environment](https://reactnative.dev/docs/set-up-your-environment) guide before proceeding.

## Step 1: Start Metro

First, you will need to run **Metro**, the JavaScript build tool for React Native.

To start the Metro dev server, run the following command from the root of your React Native project:

```sh
# Using npm
npm start

# OR using Yarn
yarn start
```

## Step 2: Build and run your app

With Metro running, open a new terminal window/pane from the root of your React Native project, and use one of the following commands to build and run your Android or iOS app:

### Android

```sh
# Using npm
npm run android

# OR using Yarn
yarn android
```

### iOS

For iOS, remember to install CocoaPods dependencies (this only needs to be run on first clone or after updating native deps).

The first time you create a new project, run the Ruby bundler to install CocoaPods itself:

```sh
bundle install
```

Then, and every time you update your native dependencies, run:

```sh
bundle exec pod install
```

For more information, please visit [CocoaPods Getting Started guide](https://guides.cocoapods.org/using/getting-started.html).

```sh
# Using npm
npm run ios

# OR using Yarn
yarn ios
```

If everything is set up correctly, you should see your new app running in the Android Emulator, iOS Simulator, or your connected device.

This is one way to run your app — you can also build it directly from Android Studio or Xcode.

## Step 3: Modify your app

Now that you have successfully run the app, let's make changes!

Open `App.tsx` in your text editor of choice and make some changes. When you save, your app will automatically update and reflect these changes — this is powered by [Fast Refresh](https://reactnative.dev/docs/fast-refresh).

When you want to forcefully reload, for example to reset the state of your app, you can perform a full reload:

- **Android**: Press the <kbd>R</kbd> key twice or select **"Reload"** from the **Dev Menu**, accessed via <kbd>Ctrl</kbd> + <kbd>M</kbd> (Windows/Linux) or <kbd>Cmd ⌘</kbd> + <kbd>M</kbd> (macOS).
- **iOS**: Press <kbd>R</kbd> in iOS Simulator.

## Congratulations! :tada:

You've successfully run and modified your React Native App. :partying_face:

### Now what?

- If you want to add this new React Native code to an existing application, check out the [Integration guide](https://reactnative.dev/docs/integration-with-existing-apps).
- If you're curious to learn more about React Native, check out the [docs](https://reactnative.dev/docs/getting-started).

# Troubleshooting

If you're having issues getting the above steps to work, see the [Troubleshooting](https://reactnative.dev/docs/troubleshooting) page.

# Learn More

To learn more about React Native, take a look at the following resources:

- [React Native Website](https://reactnative.dev) - learn more about React Native.
- [Getting Started](https://reactnative.dev/docs/environment-setup) - an **overview** of React Native and how setup your environment.
- [Learn the Basics](https://reactnative.dev/docs/getting-started) - a **guided tour** of the React Native **basics**.
- [Blog](https://reactnative.dev/blog) - read the latest official React Native **Blog** posts.
- [`@facebook/react-native`](https://github.com/facebook/react-native) - the Open Source; GitHub **repository** for React Native.

## _Как работать с проектом git?_

### На проекте используется gitflow ([link](https://www.atlassian.com/ru/git/tutorials/comparing-workflows/gitflow-workflow))

Ветка `main` - продакшн ветка
Ветка `release` - для тестирования (предпродакш проект)
Ветка `develop` - для разработки (от её создаём фича ветки)

#### Рабочий процесс

Заходим на ветку `develop`, от неё создаём побочную ветку (обязательно делаем `git pull`) и называем по имени сабтаски из jira, например `git checkout -b MYI-***`, работаем..., добавляем изменения..., коммитим....
Если `develop` был изменён, то делаем следующие действия:

- находясь на своей ветке делаем `git branch --set-upstream-to=origin/develop MYI-***`
- `git pull`
- устраняем конфликты..., добавляем изменения..., коммитим...
- `git push origin HEAD`

Переходим по ссылке в консоли на проект или же на [сайте](https://git.astondevs.ru/aston/my-care) открываем вкладку слева `Merge requests`, затем по центру снизу будет `New merge request`, слева выставляем свою ветку, справа (обязательно проверить) устанавливаем ветку `develop` и нажимаем `Compare branches and continue`. Называем title или оставляем(по коммиту). Если хотим сделать мерж, но чтобы ТехЛид пока не смотрел: прямо под title есть кнопка `Start the title with Draft`, отменить так же. В `Assignee` выставляем себя. В `Reviewer` указываем ТехЛида. Всегда можно изменить информацию о мерже, сверху справа есть кнопка `Edit`.

Проверка чужих мержей происходит на сайте во вкладке `Changes` обязательно проверить url должен заканчиваться на `.../difs`. Слева от нумерации строки есть кнопка, по нажатию на которую, мы можем оставить комментарий по коду(`Thread`).

После закрытия всех тредов и получения апрува от техлида можно нажать `Merge`.

## _Настройка Prettier и ESLint для WebStorm_

`File -> Settings -> в поиске Prettier/ESLint -> выбираем Manual Prettier Configuration -> из предложенных вариантов (если нет инициализировать проект) выбрать, что в папке node_modules/(prettier/eslint)`
