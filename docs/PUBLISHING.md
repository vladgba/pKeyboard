# pKeyboard publishing

Prepared for Play submission; this repository does not establish that a release has been uploaded or approved.

## Files

- `store/en-US/`: Play listing title, short description and full description.
- `store/review.md`: release blockers and source evidence.
- `store/data-safety.md`: disclosure worksheet requiring release review.
- `store/assets.md`: required image formats.
- `store/release-notes-draft.txt`: replace with the actual release changes.
- [Markdown product page](site/index.md).
- [Privacy policy](../privacy.md).
- [Source inventory](publication-inventory.json).

## Markdown site

Copy the contents of `docs/site/` to the app’s directory on your Markdown site. Copy the canonical privacy policy to `privacy.md` beside the product page on the server and change the product page’s privacy link to `privacy`. The checked-in link points to the canonical project file so there is only one policy to maintain. Replace availability text only with verified download links. The website domain and production links remain owner decisions. Do not upload internal review documents, source inventories or privacy drafts.

## Existing assets

- `store/icon.png`: 512 by 512 RGBA Play icon derived from `app/src/main/ic_launcher-playstore.png`.
- `docs/feature-graphic.png`: 1024 by 500 Play feature graphic; editable source is `docs/feature-graphic.svg`.
- `Screenshot.png`: existing illustrative keyboard image for README, not a verified release screenshot.
- `store/en-US/phoneScreenshots/`: two draft screenshots captured from the debug build on a virtual display. Compare with the tested signed release before uploading.

Retain originals at these paths. Confirm dimensions and format against `store/assets.md`; launcher XML and a PNG alone do not prove store compliance. Screenshots must show the tested release.

## Release review

Both modules target Android 16 (API 36). Verify behavior on Android 16 and supported older devices, then resolve the items in `store/review.md`. Capture at least two genuine, privacy-safe screenshots from the tested release. Publish the privacy policy at a stable public URL and verify it is accessible without sign-in. Complete Data safety, content rating, target audience, contact details and any account-specific testing requirements in Play Console.

Create a signed keyboard bundle using the upload key registered for this Play app. The optional voice add-on is a separate application and must be signed with the same app-signing certificate as the keyboard for their signature permission to work. When using Play App Signing, check the app-signing certificates for both listings; matching upload keys alone is not sufficient. The sample below uses the configured local key properties; never commit that file or its contents:

```bash
pocket-lock run build -- bash gradlew :app:bundleRelease :voice:bundleRelease -Pandroid.common.signingFile=/sdcard/keys/keystore.properties --offline
```

Find the bundles under `app/build/outputs/bundle/release/` and `voice/build/outputs/bundle/release/`. Verify the upload certificate, version code and final merged manifests before submitting. If no release signing configuration is provided, the shared build script can fall back to a debug key; do not upload a debug-signed or unsigned bundle. For a build without signing, pass `-Pandroid.common.unsigned=true` instead and sign it separately. The voice add-on requires its own Play listing and policy declarations if it is published separately.

## Validate publication files

```bash
python3 /sdcard/git/vkeyboard/docs/validate-publication.py
```

Official references: [app setup](https://support.google.com/googleplay/android-developer/answer/9859152), [assets](https://support.google.com/googleplay/android-developer/answer/9866151), [Data safety](https://support.google.com/googleplay/android-developer/answer/10787469), [app review](https://support.google.com/googleplay/android-developer/answer/9859455), [target API](https://support.google.com/googleplay/android-developer/answer/11926878).
