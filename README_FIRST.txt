EMAIL FLOW — ANDROID STARTER PROJECT

This is a first offline-first Android app source project, separate from your existing Netlify website.

Included in this first version:
- Paste email addresses
- Validate basic email format
- Remove duplicate addresses (case-insensitive)
- Count input, unique, duplicate and invalid addresses
- Save list and progress locally on the phone
- Open one recipient at a time in the installed email app
- Undo last opened recipient
- Copy cleaned list
- Reset saved data

Important:
- It opens a draft in Gmail/another email app. The user must review and press Send.
- It does NOT send email silently or bypass Gmail/provider sending limits.
- Local cleaning and progress do not use Netlify credits or a cloud database.
- Internet is still required to download/share the APK and use Gmail.
- This starter does not yet include shared activation keys/admin approvals. Those require an online authority/server and therefore cannot honestly be promised as unlimited-free forever.

Build instructions:
1. Create a free GitHub account.
2. Create a new repository named email-flow-android.
3. Upload all files and folders from this ZIP to the repository's main branch.
4. Build the Android project using Android Studio (Open the project folder, allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s)).
5. Test the APK on your own Android phone first.
6. Only share the tested APK with friends.

The project uses Android Gradle Plugin 8.6.1 and compile SDK 35. Android Studio may offer to install the required SDK components.


Build APK without installing Android Studio (GitHub Actions):
1. Create a new GitHub repository named email-flow-android.
2. Upload the project files and folders from this ZIP to the repository's main branch. Make sure the .github/workflows/build-apk.yml file is included.
3. Open the repository's Actions tab and enable Actions if prompted.
4. Open the workflow "Build Email Flow APK" and press Run workflow (or let it run after the first push).
5. When the run succeeds, open the run page and download the artifact named "Email-Flow-APK".
6. Extract that downloaded ZIP; it contains app-debug.apk. Test it on your own phone first.

GitHub Actions free usage is subject to GitHub's current limits and policies; this is a free-build route, not a promise of unlimited builds.
