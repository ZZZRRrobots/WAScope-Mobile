# WAScope Mobile

An Android companion app exploring on-device visual filtering for WhatsApp's chat list.

## Status

Early development. This first milestone creates the native Android project and an Accessibility Service foundation. It does **not** yet hide or reorder WhatsApp chats.

## Planned milestones

1. Native Android app and local settings.
2. Explicit user-controlled Accessibility Service activation.
3. Identify WhatsApp chat-list rows without reading message contents.
4. Prototype a visual overlay for unselected rows.
5. Test compatibility with Android 15 / HyperOS and refine limitations.

## Privacy

- No account login.
- No server or analytics.
- No message collection or transmission.
- Chat selection settings stay on-device.

Accessibility access is powerful. WAScope should use it only for the user-requested visual filtering feature, disclose what it observes, and avoid collecting message text.

## Build

Open this repository in Android Studio, or build with a compatible Android Gradle Plugin / Gradle installation and Android SDK 35.

```bash
gradle assembleDebug
```
