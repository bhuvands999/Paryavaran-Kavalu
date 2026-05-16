# Paryavaran-Kavalu Android Setup

## Maps

The Home screen uses Google Maps SDK for Android. Add your key in `local.properties`:

```properties
MAPS_API_KEY=your_real_google_maps_key
```

Enable **Maps SDK for Android** in Google Cloud Console, then restrict the key to this Android app:

```text
Package: com.swachh.paryavarankavalu
SHA-1: your debug or release SHA-1
```

## Camera

The Report screen uses Android's camera app through `ActivityResultContracts.TakePicture`.
Captured images are written to app cache through the configured `FileProvider`.

## Build Folder

This project redirects generated build files to `.android-build/app` to avoid OneDrive locking the normal `app/build` folder.
If Android Studio still runs `clean` against the old folder, close Android Studio and delete `app/build` manually.
