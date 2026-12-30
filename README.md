# MKT Mobile Online — Menu prototype

A first Android menu prototype. It includes the Scorpion/Sub-Zero inspired background, landscape fullscreen layout, and placeholder buttons for Single Player, Mods, Online, and Settings.

The game engine, licensed game image, graphics-mod loader, and online service are NOT included yet. The buttons currently show a development-stage message.

## Build in Termux

Use a compatible JDK (21 is fine), Android SDK with platform 34 and build-tools installed, and Gradle 8.7 or another compatible Gradle 8.x release.

```sh
cd MKT-Mobile-Online-Menu
gradle assembleDebug
```

APK output:
`app/build/outputs/apk/debug/app-debug.apk`

Package: `com.mktmobile.online`
