MultiFragmentApp - Android (Java) sample
========================================
What this is
-------------
Simple Android app demonstrating:
- Two fragments (SettingsFragment and ProfileFragment)
- Persistent storage with SharedPreferences
- Navigation using two buttons to switch fragments
- Data validation and confirmation messages
- "Reset Preferences" button to clear SharedPreferences

Files included
--------------
app/src/main/java/com/example/multifragmentapp/
  MainActivity.java
  SettingsFragment.java
  ProfileFragment.java

app/src/main/res/layout/
  activity_main.xml
  fragment_settings.xml
  fragment_profile.xml

app/src/main/AndroidManifest.xml
build.gradle (module) - minimal snippet
README.md (this file)

How to import and run
---------------------
1. Open Android Studio.
2. Choose 'Open' and select the folder containing this code (the 'app' folder inside).
   You may create a new Android Studio project and replace the generated app/src folder with these files.
3. Make sure app's module-level build.gradle uses AndroidX and Java 8.
4. Build and run on an emulator or device.

Notes
-----
- This is a minimal skeleton for educational purposes. You may need to update Gradle settings,
  appId, and SDK versions according to your local Android Studio setup.
- Demonstration video: record your screen while opening the app, changing settings, saving,
  switching to Profile, then closing and reopening to show persistence.

