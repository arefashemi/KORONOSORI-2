# 🎵 Koronosori (کُرنوسُری) — Android
### A Tale of Number & Melody (روایت عدد و نغمه)

A native Android application built with **Kotlin** and **Jetpack Compose (Material 3)** for exploring the seven primary Iranian classical Dastgahs, calculating 24-TET quarter-tone scale degrees, synthesizing microtonal audio, and practicing with a precision beat-matrix metronome.

## ✨ Features

- 🎼 **7 Primary Dastgahs:** Shur, Segah, Chahargah, Mahur, Homayoun, Nava, and Rast-Panjgah with smart enharmonic diatonic spelling (Koron, Sori, Sharp, Flat, Natural, Double Sharp/Flat).
- 🎹 **Interactive Microtonal Keys & Scale Playback:** Tap individual degrees or play/loop full scales synthesized in real time via Android `AudioTrack` (`261.63 * 2^(step/24)` Hz).
- ⭐ **Favorites & Personal Notes:** Save favorite Dastgah/root combinations locally with search, Dastgah filter chips, copy-to-clipboard, and inline personal notes.
- ⏱️ **Precision Metronome:** Custom time signature steppers (1–16 beats, 1/2/4/8/16 note values), BPM slider (30–250), Tap Tempo, interactive 4-level beat strength matrix (Accent, Medium, Normal, Mute), 7 Persian & world rhythm presets, and Woodblock/Beep/Tick PCM synthesis.
- 🌍 **Bilingual & Adaptive UI:** Instant Persian (RTL) / English (LTR) switching, Solfege (`دو ر می`) / Alphabet (`C D E`) notation toggle, Dark & Light modes, Vazirmatn typography, and edge-to-edge Material 3 design.
- 💡 **Tips & Info Hub:** 40 curated Persian music theory & practice tips, About Us, Col. Alinaqi Vaziri's 24-TET legacy, Changelog, and Support screen.

## 🛠 Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Audio:** Native `AudioTrack` 16-bit PCM synthesis (24-TET & Metronome)
- **Persistence:** `SharedPreferences` + `kotlinx.serialization`
- **Build:** Gradle (Kotlin DSL), AGP 9.1.1, Android SDK 36
