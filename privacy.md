# pKeyboard Privacy Policy

**Effective date:** 2026-11-16
**App:** pKeyboard (`x.vladgba.keyboard`), an open-source keyboard for Android, and its optional add-on pKeyboard Voice (`x.vladgba.keyboard.voice`)
**Developer:** Vladyslav Tishyn (vladgba), vladgba@gmail.com

## Summary

- pKeyboard has **no internet and no microphone permission**, so the keyboard itself cannot record you or send anything off your phone.
- Integrated voice typing is provided by the optional **pKeyboard Voice** add-on, which has microphone and internet permissions. Without it, pKeyboard can switch to another available voice keyboard.
- The developer **receives no data** from the app: no analytics, no crash reports, no ads, no accounts, no third-party libraries.
- Keyboard data is stored in the app’s private storage. Android device backup, if enabled, and exports you choose to create can copy it elsewhere.

The sections below explain what is stored locally, and the few cases where *other* software (Android, Google Play, your speech recognition service) may handle data under its own policy.

## What the app stores on your phone

The app saves only what you create or turn on:

- your settings, keyboard layouts, themes, macros and text-expansion dictionary;
- the app language and editor preferences;
- **touch statistics**, only if you turn on the touch heatmap (off by default). These are counts of where keys were pressed and how far from the key centre, not the text you typed or the order of key presses. Nothing is recorded in password fields or in fields that ask keyboards not to learn (for example, incognito mode). You can clear them at any time in the app.

When word learning is enabled, pKeyboard saves learned words and their frequencies locally for suggestions. It does not keep a chronological log of everything you type. You can manage and delete learned words in the Words screen. Learned words are included in keyboard backups and in dictionary exports you request.

When clipboard history is enabled, the keyboard reads the system clipboard. Clips marked sensitive by the source app are skipped. Recent entries remain in memory, up to 25 entries, and normally expire after 15 minutes (configurable). Pinned entries are saved in the app’s files until you unpin or delete them; pinned entries are included in app backups. Avoid pinning sensitive text. Text passes through the keyboard to the app you are typing in, the same as with any keyboard.

Uninstalling the app, or clearing its data in Android settings, deletes the app’s local copy. It does not delete exported files or device backups.

## Permissions

**pKeyboard**

| Permission | Why |
|---|---|
| Vibrate | Key-press vibration feedback |
| pKeyboard voice input (signature) | Talking to the pKeyboard Voice add-on. Only apps signed by the same developer can use it |

**pKeyboard Voice** (optional add-on)

| Permission | Why |
|---|---|
| Microphone (`RECORD_AUDIO`) | Voice typing only. Asked the first time you start voice typing; you can refuse or revoke it at any time |
| Internet (`INTERNET`) | Voice translation fallback (`@tr_voice`) when on-device translation is unavailable. No analytics, tracking or telemetry |

The add-on has no screen of its own. Its voice service is restricted to the companion keyboard through a signature permission.

## Voice typing

Neither pKeyboard nor the add-on recognises speech itself. When you start voice typing, the add-on uses the speech recognition service installed on your phone (for example, Google's). While you are dictating, your audio goes to that service, which may process it on the device or online under **its own** privacy policy. The *Prefer offline recognition* setting asks the service to stay on the device where supported. The microphone is used only while the voice overlay is shown.

## Online voice translation

When voice translation is requested and on-device translation is unavailable or fails, the add-on sends the recognized text and source/target language information over HTTPS to Google Translate. If that request fails, it tries MyMemory (Translated). These providers receive the text and connection metadata such as your IP address; their own retention and privacy practices apply. This is separate from the speech recognition provider’s handling of audio. Do not use online translation for text you do not want these services to receive.

## Data handled by other software

- **Android backup.** If you have turned on backup for your phone (for example, Google One / Google Drive backup), Android may include pKeyboard's settings and files in that backup. This is controlled by you in Android settings and handled under your backup provider's policy; the developer has no access to it.
- **Google Play.** If you install from Google Play, Google handles installation and its own statistics under [Google's privacy policy](https://policies.google.com/privacy). pKeyboard contains no Google libraries.
- **Sharing and links.** Exporting a layout or theme, or opening a link (such as the project page on GitHub), happens only when you choose to. The file or link goes to the app you pick, under that app's or website's policy.

## Children

pKeyboard collects no personal data from anyone, including children.

## Changes to this policy

If the app's handling of data changes, this policy will be updated before or together with that version, with a new effective date. The current version is always in the [project repository](https://github.com/vladgba/pKeyboard).

## Contact

Questions or concerns: vladgba@gmail.com
