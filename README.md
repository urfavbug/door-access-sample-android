# Secure Door Access Control sample for Android Kotlin

Grant building and room access with on-premise face recognition and anti-spoofing.

Secure Door Access Control, built on the FaceOnLive SDK, for Android (Kotlin) developers who want something concrete to extend.

## Highlights

- Turnstile and door controller integration
- 1:N identification against an enrolled staff list
- Fully on-premise, no cloud dependency
- Built on the [FaceOnLive SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), written in Kotlin
- Includes starter Kotlin source files for the app

## Quick start

1. Download the SDK files from [Face-Recognition-SDK-Android releases](https://github.com/FaceOnLive/Face-Recognition-SDK-Android/releases).
2. Request a license key from [FaceOnLive](https://solutions.faceonlive.si) and keep it out of source control.
3. Add the SDK following the integration guide in [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).
4. Open the project in Android Studio and run it on a test device.

Tip: Keep the AAR in the `libs/` folder so the SDK stays separate from your own code.

## Requirements

- Android Studio, current stable release
- An Android phone with a front camera
- The FaceOnLive Android AAR from its release page

## About this use case

Access decisions depend on an enrolment list. Keep that list on the on-premise server and make the allow or deny call there, not in the browser or on the door panel.

## Security notes

- Never commit license keys, secrets or customer images.
- Test liveness and matching with consented test data only.

## Project layout

```
door-access-sample-android/
├── README.md
├── .gitignore
├── app/build.gradle.kts
├── app/src/main/AndroidManifest.xml
└── app/src/main/java/com/example/app/MainActivity.kt
```

## Related FaceOnLive SDKs

- [Face Recognition SDK](https://solutions.faceonlive.si)
- [Face Liveness Detection SDK](https://solutions.faceonlive.si)
- [ID Card and Passport Recognition SDK](https://solutions.faceonlive.si)

Reference: [Face-Recognition-SDK-Android on GitHub](https://github.com/FaceOnLive/Face-Recognition-SDK-Android) for the engine, and the [FaceOnLive organization](https://github.com/FaceOnLive) for other SDKs.
