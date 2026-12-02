# KJVFoss

## About

KJVFoss is a native Android King James Version (KJV) Bible app built with Kotlin, Jetpack Compose, and Material 3.
It reads the bundled KJV text locally and is designed to work entirely offline, without an internet permission or external network services.
Its purpose is to offer a quiet reader and practical study tools while keeping personal data on the device.

## Features

- Read chapters by book, adjust text size, and switch between light and dark themes. A scroll-position indicator appears only while scrolling.
- Search exact Bible references and verse ranges (for example, `Genesis 1:1` or `John 1:1-5`), browse live book and chapter previews while typing, and clear the search to return to the chapter.
- Highlight or bookmark verses, copy verses or references, and browse saved passages.
- Create, edit, filter, and delete study notes, optionally linked to a book and chapter.
- The app remembers the last-read book and chapter. Bookmarks and highlights use DataStore, while notes are stored locally with Room.
- Build the debug APK with `./gradlew :app:assembleDebug`.

## Screenshots

<p>
  <img src="screenshots/reader.png" alt="KJVFoss Bible reader with reference search" width="50%">
</p>
