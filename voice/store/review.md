# pKeyboard Voice publication review

Reviewed 2026-11-16. Source commit: unavailable (no readable Git metadata).

- Target SDK 36: verify Android 16 behavior on a physical device before publishing.
- Owner must confirm developer identity/contact, production support and privacy URLs, countries, pricing, ads, target age and content rating.
- Audit runtime traffic, dependencies and final merged release manifest before signing off Data safety. Source manifest alone is not a complete data audit.
- Create a signed release AAB, test the release on a device and complete the Play Console testing/review requirements applicable to this account. Verify the signed release bundle and upload certificate before submission.

## Source evidence

Manifest: `../voice/src/main/AndroidManifest.xml`. Build: `../voice/build.gradle.kts`.

- network: `../voice/src/main/java/x/vladgba/keyboard/voice/Translator.kt`
- storage: No matches in scanned module sources; absence is not proof.
- sharing: No matches in scanned module sources; absence is not proof.
- learning_clipboard: No matches in scanned module sources; absence is not proof.
- speech_translation: `../voice/src/main/java/x/vladgba/keyboard/voice/Translator.kt`, `../voice/src/main/java/x/vladgba/keyboard/voice/VoiceService.kt`
