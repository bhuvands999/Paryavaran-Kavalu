#  Paryavaran-Kavalu (Environment Guardian)

> **Swachh Bharat 2.0 — Geo-Tagging Community Cleanliness Tool**

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Kotlin%20/%20Java-blue.svg)](https://kotlinlang.org/)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange.svg)](https://developer.android.com/topic/architecture)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**Paryavaran-Kavalu** is a community-driven, AI-assisted Android application designed to empower citizens to become environmental stewards. It addresses the critical issue of illegal garbage dumping ("Waste Blackspots") by providing a centralized, real-time reporting system with precise geo-location data.

##  The Problem
Illegal garbage dumping in open spaces poses severe public-health risks. Current reporting methods (WhatsApp, word of mouth) lack centralized tracking and precise location data, leading to missed cleanup sites, wasted volunteer time, and duplicate efforts.

##  Key Features

###  For Citizens
*   **Quick Reporting:** Capture a photo of a waste blackspot; the app auto-captures GPS coordinates.
*   **AI Classification:** Generative AI automatically classifies the waste type from the photo.
*   **Eco-Karma System:** Gamified points system to reward users for verified reports.
*   **Offline Mode:** Draft reports without an internet connection; they sync automatically when connectivity is restored.

###  For Volunteers & Admins
*   **Real-time Cleanliness Map:** A live map view where **Red Pins** indicate pending waste and **Green Pins** indicate cleaned sites.
*   **Volunteer Workflow:** View reports, claim a cleanup task, and mark the site as "Cleaned" to update the map instantly.
*   **Heatmap Analysis:** Visualize density layers to prioritize high-impact cleanup drives.

##  Tech Stack & Implementation

| Component | Technology / API | Purpose |
| :--- | :--- | :--- |
| **Platform** | Android (Min SDK 26) | Mobile Application |
| **Language** | Kotlin / Java | Core Logic |
| **Architecture** | MVVM + Repository Pattern | Clean separation of UI and Business Logic |
| **Maps** | Google Maps SDK for Android | Rendering the Cleanliness Map |
| **Location** | FusedLocationProviderClient | Accurate, battery-efficient GPS |
| **Camera** | CameraX Jetpack Library | Photo capture and preview |
| **AI/ML** | Gemini API / ML Kit | Auto-detect waste category from images |
| **Database** | Firebase Firestore | Real-time data synchronization |
| **Storage** | Firebase Storage | Hosting compressed photos |
| **Auth** | Firebase Auth (Google Sign-In) | User identity management |
| **Local DB** | Room (SQLite) | Offline storage of draft reports |
| **DI** | Hilt (Dagger) | Dependency Injection |

##  App Usage & User Flow

1.  **Report:** Citizen opens app -> Taps "New Report" -> Camera launches.
2.  **Capture:** Photo taken -> AI classifies waste type automatically.
3.  **Submit:** User confirms category -> Report saved as a **Red Pin** on the map.
4.  **Clean:** Volunteer browses map -> Selects report -> Taps "Mark as Cleaned".
5.  **Reward:** Pin turns **Green** -> Reporter earns Eco-Karma points.

##  Project Scope (Phase 1)

**In Scope:**
-  Citizen waste-blackspot reporting (Photo + GPS)
-  AI-assisted waste categorization
-  Real-time Cleanliness Map with color-coded pins
-  Volunteer workflow (View, Claim, Mark Cleaned)
-  Offline report drafting with online sync

**Out of Scope (Future Phases):**
-  Municipal waste-management backend integration
-  IoT smart-bin sensor integration
-  iOS / Web application versions
-  Monetary payment/reward systems

## ️ Installation & Setup

To run this project locally, follow these steps:

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/YOUR_USERNAME/Paryavaran-Kavalu.git
    ```

2.  **Open in Android Studio:**
    Open the project folder in Android Studio.

3.  **Firebase Configuration:**
    *   Create a project in the [Firebase Console](https://console.firebase.google.com/).
    *   Add an Android app with your package name.
    *   Download the `google-services.json` file and place it in the `app/` directory.
    *   Enable **Authentication**, **Firestore Database**, and **Storage** in the Firebase console.

4.  **Google Maps API Key:**
    *   Get an API key from the [Google Cloud Console](https://console.cloud.google.com/).
    *   Add your key to `local.properties` or `AndroidManifest.xml` as required.

5.  **Build and Run:**
    ```bash
    ./gradlew assembleDebug
    ```

##  Success Criteria
*   **GPS Accuracy:** Auto-capture of Latitude/Longitude via FusedLocationProvider.
*   **Performance:** Map load time for 500 markers < 3 seconds.
*   **Storage:** Uploaded photos compressed to <= 500 KB.
*   **Architecture:** Strict MVVM pattern with no DB/API calls in Activities.

##  Contributing
Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 📄 License
Distributed under the MIT License. See `LICENSE` for more information.

---
*Built with  for a cleaner India.*
