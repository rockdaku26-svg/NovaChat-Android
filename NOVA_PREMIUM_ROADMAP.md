# NOVA CHAT — Premium Android Messenger

NOVA CHAT is an independently branded Android messaging client built from the Telegram for Android source tree.

## Current foundation
- Telegram Android networking and client architecture remain in place.
- Native theme editor and theme preview.
- Dark/light themes, accent colours, wallpaper/background selection and text-size controls.
- Privacy, notification, data/storage, language, session and chat settings available through the upstream settings architecture.
- Native media, calling and messaging subsystems inherited from the upstream codebase.

## NOVA customization roadmap
1. Establish NOVA application identity, icons, names and package IDs for distributable variants.
2. Add a NOVA customization center that groups appearance, chat layout, sounds, privacy shortcuts and app icon controls.
3. Add curated NOVA theme presets and user-selectable accent palettes using the existing theme engine.
4. Add chat list density, bubble presentation and navigation preferences where supported by existing client APIs.
5. Verify each build variant and test settings persistence, accessibility, localization and regressions.

## Important release requirements
- This project is an unofficial Telegram-based client. Do not present it as the official Telegram app.
- Use a separately obtained Telegram API ID/hash for a public distribution build; never publish private credentials.
- Replace dummy Firebase configuration and debug/release signing material with project-owned configuration before release.
- Do not claim custom end-to-end encryption or security guarantees beyond the inherited implementation.
- Preserve all applicable upstream licenses and publish corresponding source changes.

## Working branch
Premium customization work is developed on `feature/nova-premium-customization` before review and merge to `master`.


## Build status and implementation boundaries
- The NOVA customization screen currently includes 60 selectable accent palettes and adjustable message font size, bubble corner radius, and system-bold preference.
- Palette changes use the active Telegram theme accent system; themes without editable accents are left unchanged.
- Notification sounds, app lock, custom bubble rendering, and advanced animation controls remain native/upstream or planned work; they are not represented as completed NOVA-specific features.
- CI validates the `com.nova.chat.beta` debug APK, verifies APK signing integrity, and publishes a pre-release artifact only after a successful build.
