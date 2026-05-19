# Crypexl Android Application

This repository contains the source code for the Crypexl Android application. This document provides an overview of the project, instructions for setting up the development environment, and details on the continuous integration (CI) workflow using GitHub Actions.

## Project Structure

The project is structured as a standard Android application, with the main application code located in the `app` module.

## Session & Cookie Persistence

To ensure a seamless user experience, the WebView implementation in `MainActivity.java` has been modified to persist user sessions and cookies permanently. This prevents sessions from expiring or being cleared after a certain period, ensuring that users remain logged in until they explicitly log out. The `CookieManager` is configured to accept and persist cookies, and a `flush()` operation is performed on application exit to save all active cookies to disk.

## GitHub Actions Workflow

A GitHub Actions workflow named `build-apk.yml` is configured to automate the build process for the Android application. This workflow is triggered automatically on every `push` to the `main` or `master` branches, and on every `pull_request` targeting these branches. It can also be manually triggered using `workflow_dispatch`.

### Workflow Details

- **Name**: `Build Android APK`
- **Triggers**: `push`, `pull_request` (on `main`, `master` branches), `workflow_dispatch` (manual trigger)
- **Environment**: `ubuntu-latest`
- **Steps**:
    1.  **Checkout Repository**: Clones the repository to the GitHub Actions runner.
    2.  **Set up JDK 17**: Configures the Java Development Kit (JDK) version 17 using `temurin` distribution and caches Gradle dependencies to speed up subsequent builds.
    3.  **Grant execute permission for gradlew**: Makes the Gradle wrapper script executable.
    4.  **Build Debug APK**: Compiles the application to generate a debug APK. The command used is `./gradlew assembleDebug`.
    5.  **Upload Debug APK**: Uploads the generated debug APK as a workflow artifact named `app-debug`. The APK file is located at `app/build/outputs/apk/debug/app-debug.apk`.
    6.  **Build Release APK**: Compiles the application to generate a release APK. The command used is `./gradlew assembleRelease`.
    7.  **Upload Release APK**: Uploads the generated release APK as a workflow artifact named `app-release`. The APK file is located at `app/build/outputs/apk/release/app-release-unsigned.apk`.

### How to Access Generated APKs

Once the GitHub Actions workflow completes successfully, the generated APKs (debug and release) will be available as artifacts. Follow these steps to download them:

1.  Navigate to your GitHub repository.
2.  Click on the **"Actions"** tab.
3.  Select the workflow run you are interested in (e.g., the latest successful run on the `main` branch).
4.  On the workflow run summary page, scroll down to the **"Artifacts"** section.
5.  You will find two artifacts: `app-debug` and `app-release`.
6.  Click on the desired artifact to download the corresponding APK file.

## Development Setup

To set up the development environment and build the project locally, follow these steps:

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME.git
    cd YOUR_REPOSITORY_NAME
    ```
2.  **Open in Android Studio**: Open the cloned project in Android Studio.
3.  **Sync Gradle**: Android Studio will automatically sync the Gradle files. If not, manually trigger a Gradle sync.
4.  **Build Project**: Build the project from Android Studio by selecting `Build > Make Project` or running the `assembleDebug` / `assembleRelease` Gradle tasks.

## Dependencies

The project uses the following key dependencies:

-   `androidx.appcompat`
-   `androidx.constraintlayout`
-   `com.google.android.material`
-   `androidx.browser`
-   `androidx.core:core-splashscreen`
-   `androidx.swiperefreshlayout`
-   `com.github.jaiselrahman:FilePicker`
-   `com.github.blikoon:QRCodeScanner`
-   `com.onesignal:OneSignal`
-   `com.github.bumptech.glide:glide`

For a complete list of dependencies and their versions, refer to the `app/build.gradle` file.

## License

[Specify your project license here, e.g., MIT, Apache 2.0, etc.]
