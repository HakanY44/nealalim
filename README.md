# Ne Alalım

Ne Alalım is a small Android shopping-list app for organizing items into Market and Pazar lists. It is built with Java and Android Views, and stores list data locally on the device with SQLite.

## Features

- Switch between Market and Pazar categories.
- Add items, mark them as completed, and delete individual items.
- Clear completed items in the selected category.
- Review remaining and total item counts, with an empty-list message.
- Add an item using the keyboard's Enter or Done action.
- Clear the full list after confirming the action.
- Keep shopping-list data in the app's on-device SQLite database.

## Requirements

- Android Studio with Android SDK Platform 34 installed.
- JDK 17 for the Android Gradle Plugin 8.13.2 build.
- Gradle 8.13 (the repository currently includes wrapper properties only, not the wrapper scripts or JAR).

The app's configured minimum Android version is API 24; its target SDK is API 34.

## Build

Clone the repository and open it in Android Studio, then allow Gradle to sync:

```sh
git clone https://github.com/HakanY44/nealalim.git
cd nealalim
```

To build from a terminal with Gradle 8.13 installed, run:

```sh
gradle assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Project layout

```text
app/src/main/java/com/example/nealalim/  Java application source
app/src/main/res/                       Layouts, drawable resources, and themes
app/src/main/AndroidManifest.xml        Android application manifest
```

## Data and privacy

Shopping items are stored locally in the app's SQLite database. The current source declares no network permissions or remote service integration.

## Contributing

Bug reports and focused pull requests are welcome. Please describe the change and include the Android/Gradle environment used to verify it. The included GitHub Actions workflow is configured to build the debug APK for pushes and pull requests targeting `main`.

## License

No license has been selected for this repository yet. Until a license is added, reuse and redistribution are not granted by this project.
