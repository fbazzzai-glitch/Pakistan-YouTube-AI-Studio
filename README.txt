PAKISTAN YOUTUBE AI STUDIO — Android project
============================================

What this first version does
- Lets you optionally select a video from your phone.
- You enter the real topic, a short description, optional keywords and channel name.
- Generates a suggested YouTube title, description, tags and hashtags.
- Each result has its own Copy button.
- Works locally; no account or paid API key is required.

Important limitation
This starter version does NOT watch, transcribe, or understand the video file. The selected file is only recorded as a selection in the app. For accurate SEO, type what is actually in the video. Automatic video understanding would need an on-device speech/video model or an AI service, which may have device, data, or usage costs. No tool can guarantee views or monetization.

Build an APK with Android Studio
1. Install Android Studio on a computer.
2. Extract this ZIP.
3. In Android Studio choose File > Open and select the extracted PakistanYouTubeAIStudio folder.
4. Allow Gradle sync. If asked, install Android SDK Platform 35 and use JDK 17.
5. Choose Build > Build Bundle(s) / APK(s) > Build APK(s).
6. When it finishes, click "locate". The APK is usually:
   app/build/outputs/apk/debug/app-debug.apk
7. Copy that APK to your Android phone and install it. You may need to allow installation from that file manager.

To make a release APK:
Build > Generate Signed Bundle / APK > APK, then create and safely keep your own signing key.

Project details
- App name: Pakistan YouTube AI Studio
- Package: com.pakistanjobs.youtubeaistudio
- Minimum Android: 6.0 (API 23)
- No video upload, no network permission, no API key.

SEO advice
Use truthful, specific keywords. Tags have limited influence compared with the video's actual topic, viewer interest, title, thumbnail and watch experience. Review generated text before publishing.
