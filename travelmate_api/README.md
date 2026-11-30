# 🌍 TravelMate - Smart Travel Companion App

**TravelMate** is a full-stack Android application designed to help users discover popular travel destinations in Cambodia. Unlike simple UI demos, this project allows users to interact with a **real backend server (PHP & MySQL)**, enabling features like user authentication, profile management, and dynamic content updates.

## 📱 Screenshots

| Login Screen | Home Dashboard | Profile Settings | Edit Profile |
|:---:|:---:|:---:|:---:|
| <img src="screenshots/login.png" width="200"/> | <img src="screenshots/home.png" width="200"/> | <img src="screenshots/profile.png" width="200"/> | <img src="screenshots/edit.png" width="200"/> |

*(Please replace the paths above with your actual screenshot files)*

## ✨ Key Features

### 🔐 Advanced User System
- **Authentication:** Secure Sign Up & Login using MySQL Database.
- **Session Management:** Auto-login functionality using `SharedPreferences`.
- **Profile Management:** Users can update their **Name** and **Password**.
- **Media Upload:** Upload Profile Picture from Gallery to Server (Base64 encoding).
- **Account Control:** Permanent "Delete Account" feature (Removes user data & images from server).

### 🏝️ Destination Discovery
- **Dynamic Data:** Fetches Categories and Popular Places from a custom PHP API.
- **Smart Image Loading:** Uses **Glide** to load images from server URLs with caching and error handling.
- **Detail View:** (Expandable) View details of specific locations.

### 🎨 Modern UI/UX
- **Immersive Design:** Full-screen layouts, curved headers, and gradient cards.
- **Dark Overlay:** Enhanced text readability on image backgrounds.
- **Smooth Navigation:** Bottom Navigation Bar with Fragment switching.

## 🛠 Technology Stack

### Mobile (Android)
- **Language:** Java
- **Architecture:** MVVM (Model-View-ViewModel)
- **Networking:** Retrofit2 & GSON
- **Dependency Injection:** Hilt (Dagger)
- **Image Loading:** Glide
- **Local Storage:** SharedPreferences (Session), Room (Optional Cache)
- **UI:** ConstraintLayout, CardView, RecyclerView, NestedScrollView

### Backend (Server)
- **Language:** PHP (Native)
- **Database:** MySQL (phpMyAdmin)
- **Server Environment:** XAMPP (Apache)
- **API Type:** RESTful JSON API

## 🔌 API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/register.php` | Register a new user with default avatar |
| `POST` | `/login.php` | Authenticate user & return session data |
| `GET` | `/get_places.php` | Fetch list of popular destinations |
| `POST` | `/update_user.php` | Update User Name & Password |
| `POST` | `/update_profile_pic.php` | Upload new profile image to server |
| `POST` | `/delete_user.php` | Delete user account permanently |

## 🚀 Setup & Installation

1.  **Backend Setup:**
    - Install **XAMPP**.
    - Create database `travelmate_db` and import the SQL script.
    - Copy `travelmate_api` folder to `htdocs`.
    - Update `db_connect.php` with your database credentials.
2.  **Android Setup:**
    - Open project in **Android Studio**.
    - Go to `di/NetworkModule.java` and update `BASE_URL` with your IPv4 Address (e.g., `http://192.168.1.X/travelmate_api/`).
    - Sync Gradle & Run on Emulator/Device.

## 👤 Author

**[Your Name / Visal]**  
*Aspiring Mobile & Backend Developer*

---
© 2024 TravelMate Project.