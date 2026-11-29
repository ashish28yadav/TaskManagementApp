# 📱 Task Management & To-Do List Application (Auspify)

[![Android](https://img.shields.io/badge/Platform-Android-green.svg?logo=android)](https://www.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin%202.2.10-purple.svg?logo=kotlin)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4.svg?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Material 3](https://img.shields.io/badge/Design-Material%203-7B1FA2.svg)](https://m3.material.io)
[![Spring Boot](https://img.shields.io/badge/Backend-Spring%20Boot%203.2.5-6DB33F.svg?logo=springboot)](https://spring.io/projects/spring-boot)
[![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2B%20MVVM-orange.svg)]()
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A modern, production-grade Android productivity application built for **Auspify** featuring pixel-accurate Figma design translation, fluid Jetpack Compose UI, interactive task management workflows, and a full-stack Java **Spring Boot REST API** backend with Retrofit network integration.

---

## 📸 Screen Previews & UI Walkthrough

All screens have been faithfully implemented according to Figma specifications with 100% declarative Compose components, soft background gradient glows, dynamic scaling, and custom bottom navigation.

<table align="center">
  <tr>
    <td align="center" width="33%"><b>1. Onboarding & Start</b></td>
    <td align="center" width="33%"><b>2. Home Dashboard</b></td>
    <td align="center" width="33%"><b>3. Today's Tasks</b></td>
  </tr>
  <tr>
    <td align="center">
      <img src="docs/screenshots/start_screen.png" width="240" alt="Start Screen" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
    <td align="center">
      <img src="docs/screenshots/home_screen.png" width="240" alt="Home Screen" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
    <td align="center">
      <img src="docs/screenshots/todays_tasks.png" width="240" alt="Today's Tasks" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
  </tr>
  <tr>
    <td align="center"><i>Subtle floating 3D icons & CTA</i></td>
    <td align="center"><i>Productivity Summary, In-Progress & Groups</i></td>
    <td align="center"><i>Interactive Date Selector & Filter Chips</i></td>
  </tr>
  <tr>
    <td align="center" width="33%"><b>4. Add Project Form</b></td>
    <td align="center" width="33%"><b>5. Documents & Files</b></td>
    <td align="center" width="33%"><b>6. My Profile & Settings</b></td>
  </tr>
  <tr>
    <td align="center">
      <img src="docs/screenshots/add_project.png" width="240" alt="Add Project" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
    <td align="center">
      <img src="docs/screenshots/documents_screen.png" width="240" alt="Documents Screen" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
    <td align="center">
      <img src="docs/screenshots/profile_screen.png" width="240" alt="Profile Screen" style="border-radius: 12px; box-shadow: 0 4px 8px rgba(0,0,0,0.1);"/>
    </td>
  </tr>
  <tr>
    <td align="center"><i>Form Validation & Success Dialog</i></td>
    <td align="center"><i>Project Documents, Size & Metadata</i></td>
    <td align="center"><i>User Stats, Avatar & Account Options</i></td>
  </tr>
</table>

---

## ✨ Key Features

- **🎨 Pixel-Accurate Figma Implementation**: Faithfully reproduces white backgrounds, pastel card accents (`#E8F4FE`, `#FFF0E6`, `#F3E8FF`), vibrant primary purple accent (`#5E3BF6`), and Lexend Deca typography.
- **✨ Organic Floating Animations**: High-performance `rememberInfiniteTransition` animations on the Start screen where surrounding 3D elements (stopwatch, calendar, pie chart, notifications) bob gently while the central hero image stays stationary.
- **⚡ Reactive Task Management**: Click any task card on Today's Tasks screen to instantly toggle completion status (`To-do` ➔ `In Progress` ➔ `Done`) with real-time status pill color updates.
- **📊 Dynamic Filter & Date Selector**: Filter tasks dynamically by status ("All", "To do", "In Progress", "Completed") or date cards (`May 23` – `May 27`).
- **➕ Project Creation & Success Overlay**: Complete project form with Task Group dropdown, multi-line description, date pickers, logo customization, and an animated **Success Modal Dialog** with a checkmark badge.
- **🌐 Full-Stack Spring Boot Integration**: Android Retrofit network client connects to a local **Java Spring Boot** REST API (`backend/`) with H2 JPA database persistence and offline sample data caching.
- **📱 Responsive Layout & Seamless Bottom Bar**: Eliminates bottom bar gaps across all Android screen sizes and gesture navigation bars.

---

## 🛠 Tech Stack & Architecture

### Android Frontend (`:app`)
- **Language**: Kotlin 2.2.10
- **UI Framework**: Jetpack Compose & Material 3
- **Async & Reactive State**: Kotlin Coroutines, `StateFlow`, `viewModelScope`
- **Architecture Pattern**: Clean Architecture + MVVM (Model-View-ViewModel)
- **Networking**: Retrofit 2.11.0, Gson Converter, OkHttp3 Logging Interceptor
- **Build System**: Android Gradle Plugin (AGP) 9.4.1, Gradle 9.6.0
- **SDK Target**: Compile SDK 37, Target SDK 37, Min SDK 29

### Java Backend (`backend/`)
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.5 (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`)
- **Database**: H2 In-Memory Database (`jdbc:h2:mem:taskdb`) with Spring Data JPA
- **REST Endpoints**:
  - `GET /api/user/profile`: Returns Livia Vaccaro user profile data.
  - `GET /api/projects` & `POST /api/projects`: Retrieves and saves projects.
  - `GET /api/tasks` & `POST /api/tasks`: Retrieves and updates task items.

---

## 📂 Project Structure

```
TaskManagementApp/
├── app/                              # Android Frontend Application
│   ├── src/main/java/com/ashish/taskmanagementapp/
│   │   ├── data/                     # Remote DTOs, Retrofit Service & Repository
│   │   │   ├── remote/               # TaskApiService, NetworkClient, TaskDtos
│   │   │   └── repository/           # TaskRepository with fallback caching
│   │   ├── ui/                       # Jetpack Compose UI & ViewModels
│   │   │   ├── start/                # Start / Onboarding Screen
│   │   │   ├── home/                 # Home Dashboard & Reusable Components
│   │   │   ├── task/                 # Today's Tasks Screen & Components
│   │   │   ├── project/              # Add Project Screen & Success Overlay
│   │   │   ├── documents/            # Documents & Files Screen
│   │   │   ├── profile/              # User Profile & Settings Screen
│   │   │   └── theme/                # Material 3 Theme, AppColors & AppTypes
│   │   └── MainActivity.kt           # Main Activity & Tab Navigation Controller
│   └── src/main/res/                 # Drawables, Vector Icons & App Resources
├── backend/                          # Java Spring Boot REST API Backend
│   ├── pom.xml                       # Maven Configuration (Spring Boot 3.2.5, Java 17)
│   └── src/main/
│       ├── java/com/ashish/taskmanagement/backend/
│       │   ├── config/DataInitializer.java   # Database Seeding
│       │   ├── controller/           # REST API Controllers (User, Project, Task)
│       │   ├── model/                # JPA Entities
│       │   └── repository/           # Spring Data JPA Repositories
│       └── resources/application.properties  # Server Port 8080 & H2 DB Configuration
└── README.md                         # Project Documentation
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Android Studio Ladybug / 2026.2+
- **JDK**: Java Development Kit 17 or higher
- **Android Device/Emulator**: Running Android 10 (API Level 29) or higher

### 1. Clone the Repository
```bash
git clone https://github.com/ashish28yadav/TaskManagementApp.git
cd TaskManagementApp
```

### 2. Run the Java Spring Boot Backend
Open a terminal in the `backend/` folder and launch the Spring Boot service:
```bash
cd backend
./mvnw spring-boot:run
```
*(The backend REST API starts at `http://localhost:8080/` with pre-seeded sample data).*

### 3. Run the Android Frontend App
1. Open `TaskManagementApp` in Android Studio.
2. Select an Android Emulator or connected physical device.
3. Click **Run** (`Shift + F10`) or execute:
```bash
./gradlew app:assembleDebug
```

---

## 📄 License
This project is released under the [MIT License](LICENSE).
