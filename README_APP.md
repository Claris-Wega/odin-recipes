# Laikipia Travel (Android, Kotlin, Jetpack Compose)

Four-tab travel guide for Laikipia County, Kenya:
- Home
- Attractions (Ol Pejeta, Mt Kenya Sirimon, Ol Jogi, Ngare Ndare, Solio)
- Hotels (Fairmont Mt Kenya Safari Club, Sweetwaters Serena, Elewana Loisaba, Alpine Retreat)
- Map (Google Maps Compose markers for all of the above)

## Build
1. Open this folder in Android Studio.
2. Ensure Android Gradle Plugin 8.6+, Kotlin 2.0+.
3. Put your Google Maps key in `app/src/main/res/values/strings.xml` for `google_maps_key`.
   - Create a key in Google Cloud Console with Maps SDK for Android enabled.
4. Run the `app` configuration on a device with Google Play services.

## Notes
- Uses Material 3 with a bright savanna-inspired palette.
- Data is static in `data/Models.kt` as seed content with approximate coordinates.
- Images are royalty-free Unsplash placeholders.
