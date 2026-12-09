# ADEO Mobile — UI prototype 0.2

Native Android app prototype (Kotlin + Jetpack Compose), redesigned independently from the ADEO.PRO website.

## What is included
- Native home screen and Fiat Professional entry.
- Native VIN, VIN/Frame and model/catalog selection screens.
- Search and cart placeholders.
- Dark graphite visual style with orange accents.
- GitHub Actions workflow to build a debug APK in the cloud.

## Important
This is a visual prototype. It does **not** connect to ADEO.PRO and does not contain its catalog data. VIN lookup, model lists, product search, cart and ordering are placeholders until an authorized API or permitted data export is available.

## Build in the cloud from a phone
1. Create a GitHub repository and upload the contents of this folder (not the ZIP file itself).
2. Open the repository's **Actions** tab.
3. Select **Build ADEO Mobile APK** and tap **Run workflow** (or wait for the first push build).
4. Open the completed workflow run, scroll to **Artifacts**, and download `ADEO-Mobile-APK`.
5. The downloaded ZIP contains `ADEO-Mobile.apk`. Extract it and install it on Android.

Package: `pro.adeo.mobile`  
Version: `0.2.0`  
Minimum Android: 8.0 (API 26)
