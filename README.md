# 🌍 TravelMate - Smart Travel Companion App

![TravelMate Thumbnail](screenshots/thumbnail.png)

<p align="center">
  <img src="https://img.shields.io/badge/Android-Java-orange?style=for-the-badge&logo=android" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Backend-PHP-777BB4?style=for-the-badge&logo=php" />
  <img src="https://img.shields.io/badge/Database-MySQL-4479A1?style=for-the-badge&logo=mysql" />
</p>

## **TravelMate** is a full-stack Android application designed to help users discover popular travel destinations in Cambodia. Unlike simple UI demos, this project connects to a **custom RESTful backend server (PHP & MySQL)**, enabling real-time user authentication, profile media uploads, and dynamic content management.

## 📱 App Screenshots

|                  Login Screen                  |                Home Dashboard                 |                 Profile Settings                 |                 Edit Profile                  |
| :--------------------------------------------: | :-------------------------------------------: | :----------------------------------------------: | :-------------------------------------------: |
| <img src="screenshots/login.png" width="200"/> | <img src="screenshots/home.png" width="200"/> | <img src="screenshots/profile.png" width="200"/> | <img src="screenshots/edit.png" width="200"/> |

---

## ✨ Key Features

### 🔐 Advanced User System

- **Authentication:** Secure Sign Up & Login using a remote **MySQL Database**.
- **Session Management:** Auto-login functionality using `SharedPreferences`.
- **Profile Management:** Users can update their **Name** and verify old passwords before updating their **Password**.
- **Media Upload:** Upload Profile Picture from Gallery to the PHP Server (**Base64 encoding**).
- **Account Control:** Permanent "Delete Account" feature that removes user records from the database.

### 🏝️ Destination Discovery

- **Dynamic Data:** Fetches popular Cambodia travel destinations (Angkor Wat, Koh Rong, Phnom Kulen, etc.) from a custom PHP API.
- **Smart Image Loading:** Uses **Glide** to load destination and avatar images from server URLs with caching.
- **Smooth Navigation:** Modern Material UI with Bottom Navigation Bar and Fragment switching.

---

## 🛠 Technology Stack

### 📱 Mobile (Android)

- **Language:** Java
- **Architecture:** MVVM (Model-View-ViewModel)
- **Networking:** [Retrofit2](https://square.github.io/retrofit/) & GSON
- **Dependency Injection:** [Hilt (Dagger)](https://dagger.dev/hilt/)
- **Image Loading:** [Glide](https://github.com/bumptech/glide)
- **Local Storage:** SharedPreferences
- **UI:** XML, ConstraintLayout, CardView, RecyclerView, NestedScrollView

### 🖥️ Backend (Server)

- **Language:** PHP (Native)
- **Database:** MySQL (phpMyAdmin)
- **Server Environment:** XAMPP (Apache)
- **API Type:** RESTful JSON API

---

## 🔌 API Endpoints (`travelmate_api`)

| Method | Endpoint                  | Description                                  |
| :----- | :------------------------ | :------------------------------------------- |
| `POST` | `/register.php`           | Register a new user with a default avatar    |
| `POST` | `/login.php`              | Authenticate user & return session JSON data |
| `GET`  | `/get_places.php`         | Fetch list of popular travel destinations    |
| `POST` | `/update_name.php`        | Update user display name                     |
| `POST` | `/check_old_password.php` | Verify current password before changing      |
| `POST` | `/update_user.php`        | Update user name and password                |
| `POST` | `/update_profile_pic.php` | Upload Base64 profile image to server        |
| `POST` | `/delete_user.php`        | Delete user account permanently              |

---

## 🚀 Setup & Installation

### 1. Backend Setup (XAMPP)

1. Install and start **Apache** and **MySQL** in **XAMPP**.
2. Open `phpMyAdmin`, create a database named `travelmate_db`, and import `travelmate_api/travelmate_db.sql`.
3. Copy the `travelmate_api` folder into `C:\xampp\htdocs\`.
4. Check `db_connect.php` to ensure your MySQL credentials match.

### 2. Android App Setup

1. Clone this repository:
    ```bash
    git clone https://github.com/reabphirom002/TravelMate.git
    ```
2. Open the **`TravelMate`** folder in **Android Studio**.
3. Update `BASE_URL` in `di/NetworkModule.java`:
    - For **Emulator**: `http://10.0.2.2/travelmate_api/`
    - For **Physical Device**: Use your PC's IPv4 Address (e.g., `http://192.168.1.X/travelmate_api/`)
4. Sync Gradle & Run on an Emulator or Physical Device.

---

## 👤 Author

Developed by **Reab Phirom**  
_Mobile App & Backend Developer_  
GitHub: [@reabphirom002](https://github.com/reabphirom002)

---

© 2026 Reab Phirom. All Rights Reserved.
