SNAPP - EDUCATIONAL UI DEMO

This is an independent educational demonstration app inspired by common ride-hailing app layouts. It is not the official Snapp app and is not affiliated with Snapp.

Features in this demo:
- Local registration with first name, last name and mobile number
- Profile information saved only on this device using Android SharedPreferences
- Home screen with illustrative service tiles and a map placeholder
- Navigation to profile, trip history, messages, wallet, support and settings
- Empty trip history and empty messages/wallet states (no fabricated transactions)
- No backend, SMS verification, real map, GPS, payment or ride dispatch

BUILD APK ON GITHUB (no Android Studio needed):
1. Create a new GitHub repository.
2. Extract this ZIP and upload all its contents to the repository root (do not upload the ZIP itself).
3. Open the Actions tab. The workflow named "Build Android APK" starts on push to main; it can also be started using Run workflow.
4. Open the completed workflow run and download the artifact named "Snapp-Demo-debug-APK".
5. Extract the artifact ZIP to get app-debug.apk, then install it on an Android phone. You may need to allow installation from that source.

The first registration is a local demo only. It does not send an SMS or verify ownership of the phone number.
