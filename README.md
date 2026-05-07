# 🚦 Namma-Raste Reporter
### Android App — MindMatrix VTU Internship Program | Project #82

> A "One-Click" civic infrastructure reporting tool that lets citizens photograph potholes, broken streetlights, and garbage dumping spots — generating a ticket ID and bridging the gap between the citizen and local maintenance authorities.

---

## 📋 Table of Contents

1. [Project Overview](#1-project-overview)
2. [Problem Statement](#2-problem-statement)
3. [App Vision](#3-app-vision)
4. [App Flow](#4-app-flow)
5. [Screens & UI Specification](#5-screens--ui-specification)
6. [Database Schema](#6-database-schema)
7. [Architecture](#7-architecture)
8. [Tech Stack](#8-tech-stack)
9. [Feature Roadmap](#9-feature-roadmap)
10. [Project Structure](#10-project-structure)
11. [Key Implementation Notes](#11-key-implementation-notes)
12. [UI Design Guidelines](#12-ui-design-guidelines)
13. [Success Criteria](#13-success-criteria)
14. [Impact Goals](#14-impact-goals)

---

## 1. Project Overview

| Field         | Details                                      |
|---------------|----------------------------------------------|
| **App Name**  | Namma-Raste Reporter                         |
| **Domain**    | Android App Development using GenAI          |
| **Category**  | Infrastructure / Civic Tech                  |
| **Language**  | Kotlin                                       |
| **Min SDK**   | API 24 (Android 7.0)                         |
| **Target SDK**| API 34 (Android 14)                          |

---

## 2. Problem Statement

Potholes and broken streetlights are major causes of road accidents. Currently, reporting these issues to municipal authorities involves:
- Filing complex paperwork at offices
- No way to track if the complaint was received
- No ticket or reference number given to citizens
- No feedback loop — citizen never knows if the issue was resolved

**This app solves all of the above with a single photo + one tap.**

---

## 3. App Vision

**Namma-Raste** (Kannada: *Our Road*) is a rapid-response infrastructure reporting tool.

- Citizen opens app → takes photo → selects issue type → app auto-captures GPS location
- App generates a unique **Ticket ID** (e.g., `NR-20240601-00042`)
- Report is saved locally (Room DB) and optionally synced to Firebase
- Citizen can track complaint status: `Pending → In Progress → Resolved`
- Local authorities (future scope) can update statuses through an admin panel

---

## 4. App Flow

```
Splash Screen
     │
     ▼
Is user logged in? ──YES──► Dashboard
     │
    NO
     │
     ▼
Login / Sign Up Page
     │
     ▼
Dashboard  ◄──────────────────────────────────────────┐
     │                                                 │
     ├──[Bottom Nav: Feed Tab]──► News & Impact Feed   │
     │                                                 │
     ├──[Bottom Nav: Profile Tab]──► Profile / Logout  │
     │                                                 │
     └──[FAB (+) Bottom Right]──► Report Issue Screen  │
                                        │              │
                                        ▼              │
                              Capture Image (CameraX)  │
                              Get Location (Fused)     │
                              Select Issue Type        │
                              Add Description          │
                              Submit                   │
                                        │              │
                                        ▼              │
                              Generate Ticket ID       │
                              Save to Room DB          │
                                        │              │
                                        └──────────────┘
                                  (back to Dashboard)

Dashboard
     │
     └──[Tap any complaint card]──► Status / Detail Screen
                                         │
                                         ▼
                                   Ticket ID
                                   Issue Type
                                   Photo
                                   Location
                                   Status (Pending/In Progress/Resolved)
                                   Timestamp
```

### Session Management

- On first launch or after explicit logout → show Login/Signup screen
- On subsequent launches (user logged in) → skip auth, go straight to Dashboard
- Use `SharedPreferences` or `DataStore` to persist login state
- Logout clears the stored session and navigates back to Login

---

## 5. Screens & UI Specification

### 5.1 Splash Screen

- **Purpose:** App entry point with branding animation
- **Duration:** ~2 seconds, then auto-navigate
- **Elements:**
  - App logo (road icon or custom SVG)
  - App name: "Namma-Raste"
  - Tagline: *"Report. Track. Resolve."*
  - Animated logo reveal (fade-in or scale-up)
- **Navigation logic:**
  ```
  if (isLoggedIn) → Dashboard
  else → Login/Signup
  ```

---

### 5.2 Login / Sign Up Screen

- **Purpose:** Authenticate user; shown only when not logged in
- **Layout:** Single screen with toggle between Login and Signup modes
- **Login Fields:**
  - Email (EditText)
  - Password (EditText, `inputType="textPassword"`)
  - Login Button
  - "Don't have an account? Sign Up" toggle link
- **Sign Up Fields:**
  - Full Name
  - Email
  - Password
  - Confirm Password
  - Sign Up Button
  - "Already have an account? Login" toggle link
- **Validation:**
  - Empty field checks
  - Email format validation
  - Password minimum 6 characters
  - Confirm Password must match
- **On Success:**
  - Save login state (`isLoggedIn = true`, store user ID)
  - Navigate to Dashboard
- **Storage:** User stored in Room DB (`users` table)

---

### 5.3 Dashboard (Main Screen)

- **Purpose:** Home screen showing all submitted complaints
- **Layout:**
  - Top: App bar with title "Namma-Raste 🚦"
  - Middle: RecyclerView of complaint cards
  - Bottom: Bottom Navigation Bar (3 tabs)
  - Bottom Right: Floating Action Button (+) to report new issue

- **Bottom Navigation Tabs:**

  | Tab | Icon | Screen |
  |-----|------|--------|
  | Dashboard | `ic_home` | Complaints list (default) |
  | Feed | `ic_newspaper` | News & impacts feed |
  | Profile | `ic_person` | User profile & logout |

- **Complaint Card (each RecyclerView item):**
  ```
  ┌─────────────────────────────────────────┐
  │  [Thumbnail Image]   Issue Type Label   │
  │                      📍 Location        │
  │                      🕐 Timestamp       │
  │                      Status Chip:       │
  │                      [🟡 Pending]       │
  └─────────────────────────────────────────┘
  ```
  - Tap card → open Status/Detail Screen for that ticket

- **Empty State:** Show illustration + "No reports yet. Tap + to report an issue."

---

### 5.4 Report Issue Screen

- **Purpose:** Capture and submit a new infrastructure complaint
- **Trigger:** FAB (+) on Dashboard
- **Layout (ScrollView):**

  ```
  ┌──────────────────────────────────────┐
  │         REPORT AN ISSUE              │
  │                                      │
  │  [Camera Preview / Selected Image]   │
  │  [📷 Take Photo]  [🖼 Gallery]       │
  │                                      │
  │  Issue Type:                         │
  │  ◉ Pothole  ○ Streetlight  ○ Garbage │
  │                                      │
  │  📍 Location: [Fetching...]          │
  │  lat: 12.9716, lng: 77.5946          │
  │                                      │
  │  Description (optional):             │
  │  ┌────────────────────────────────┐  │
  │  │ e.g. Large pothole near bus... │  │
  │  └────────────────────────────────┘  │
  │                                      │
  │        [  SUBMIT REPORT  ]           │
  └──────────────────────────────────────┘
  ```

- **Issue Types (RadioGroup or Chip group):**
  - 🕳️ Pothole
  - 💡 Streetlight
  - 🗑️ Garbage

- **Camera:**
  - Use CameraX to capture image
  - Save image to internal app storage
  - Store `imageUri` in DB
  - Also allow selecting from gallery as fallback

- **Location:**
  - Use `FusedLocationProviderClient`
  - Auto-fetch on screen open
  - Show "📍 Fetching location..." spinner, then display lat/lng
  - Request `ACCESS_FINE_LOCATION` permission
  - Graceful fallback if denied: show manual input or "Location unavailable"

- **On Submit:**
  1. Validate: image must be selected, issue type must be chosen
  2. Generate Ticket ID (see format below)
  3. Create `Complaint` object with all fields
  4. Insert into Room DB
  5. Show success Snackbar/Toast: `"Report submitted! Ticket: NR-20240601-00042"`
  6. Navigate back to Dashboard

- **Ticket ID Format:**
  ```
  NR-YYYYMMDD-XXXXX
  Example: NR-20240601-00042

  NR     = Namma-Raste prefix
  YYYYMMDD = Date of submission
  XXXXX  = 5-digit zero-padded auto-increment ID from Room DB
  ```

---

### 5.5 Status / Detail Screen

- **Purpose:** View full details and current status of a single complaint
- **Trigger:** Tap on any complaint card in Dashboard
- **Pass via Intent:** `complaintId: Long`

- **Layout:**
  ```
  ┌──────────────────────────────────────┐
  │  ← Back         Ticket Detail        │
  │                                      │
  │  [Full-width complaint image]        │
  │                                      │
  │  🎫 Ticket ID:  NR-20240601-00042    │
  │  🔧 Issue Type: Pothole              │
  │  📍 Location:   12.9716, 77.5946    │
  │  🕐 Reported:   June 1, 2024 10:30  │
  │  📝 Description: Large pothole near  │
  │                  the main bus stop   │
  │                                      │
  │  ─────── STATUS ──────────────────   │
  │                                      │
  │  ●──────────○────────────○           │
  │  Pending   In Progress  Resolved     │
  │  (progress stepper UI)               │
  │                                      │
  └──────────────────────────────────────┘
  ```

- **Status Indicator:** 3-step progress bar or stepper
  - 🟡 Pending (Yellow)
  - 🔵 In Progress (Blue)
  - 🟢 Resolved (Green)

---

### 5.6 Feed Screen (Tab 2)

- **Purpose:** Show civic news, impact metrics, and local updates
- **Content (static or later dynamic):**
  - Cards showing "X potholes fixed this month"
  - Local government news headlines
  - Impact stats: total reports, resolved count
- **Layout:** RecyclerView of news/stat cards
- **Future scope:** Pull from a public RSS feed or Firebase collection

---

### 5.7 Profile Screen (Tab 3)

- **Purpose:** View and edit user info; logout
- **Elements:**
  - User avatar (initials placeholder)
  - Display Name
  - Email (read-only)
  - Edit Name button
  - "My Reports" count summary
  - **Logout Button** → clears session → navigates to Login screen

---

## 6. Database Schema

### 6.1 `complaints` Table

```kotlin
@Entity(tableName = "complaints")
data class Complaint(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val ticketId: String,        // "NR-20240601-00042"
    val imageUri: String,        // file:///data/user/0/.../complaint_42.jpg
    val issueType: String,       // "Pothole" | "Streetlight" | "Garbage"
    val description: String?,    // optional free text
    val latitude: Double,        // 12.9716
    val longitude: Double,       // 77.5946
    val status: String,          // "Pending" | "In Progress" | "Resolved"
    val timestamp: Long,         // System.currentTimeMillis()
    val userId: Long             // FK → users.id
)
```

**Status Enum (recommended):**
```kotlin
enum class ComplaintStatus(val displayName: String) {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved")
}
```

**Issue Type Enum:**
```kotlin
enum class IssueType(val displayName: String, val emoji: String) {
    POTHOLE("Pothole", "🕳️"),
    STREETLIGHT("Streetlight", "💡"),
    GARBAGE("Garbage", "🗑️")
}
```

---

### 6.2 `users` Table

```kotlin
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,
    val email: String,
    val passwordHash: String,    // store hashed password, NEVER plaintext
    val createdAt: Long          // System.currentTimeMillis()
)
```

> ⚠️ **Security Note:** Hash passwords before storing. Use `BCrypt` or at minimum `MessageDigest.getInstance("SHA-256")`. Never store plaintext passwords.

---

### 6.3 Room DAO Interfaces

```kotlin
// ComplaintDao.kt
@Dao
interface ComplaintDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComplaint(complaint: Complaint): Long

    @Query("SELECT * FROM complaints WHERE userId = :userId ORDER BY timestamp DESC")
    fun getAllComplaints(userId: Long): Flow<List<Complaint>>

    @Query("SELECT * FROM complaints WHERE id = :id")
    suspend fun getComplaintById(id: Long): Complaint?

    @Query("UPDATE complaints SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String)

    @Query("SELECT COUNT(*) FROM complaints WHERE userId = :userId")
    suspend fun getComplaintCount(userId: Long): Int
}

// UserDao.kt
@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Long): User?
}
```

---

### 6.4 Room Database

```kotlin
@Database(
    entities = [Complaint::class, User::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun complaintDao(): ComplaintDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_raste_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
```

---

## 7. Architecture

This project follows **MVVM (Model-View-ViewModel)** with a Repository pattern.

```
┌─────────────────────────────────────────────────────┐
│                   UI Layer                          │
│  Activities / Fragments (XML layouts)               │
│  Observe LiveData / StateFlow from ViewModel        │
└───────────────────┬─────────────────────────────────┘
                    │ observes / calls
┌───────────────────▼─────────────────────────────────┐
│                ViewModel Layer                      │
│  ComplaintViewModel, AuthViewModel                  │
│  Holds UI state, calls Repository functions         │
│  Survives configuration changes                     │
└───────────────────┬─────────────────────────────────┘
                    │ calls
┌───────────────────▼─────────────────────────────────┐
│               Repository Layer                      │
│  ComplaintRepository, UserRepository                │
│  Single source of truth                             │
│  Decides: Room DB vs Firebase (future)              │
└───────────────────┬─────────────────────────────────┘
                    │ queries
┌───────────────────▼─────────────────────────────────┐
│               Data Layer                            │
│  Room Database (local)                              │
│  DAOs: ComplaintDao, UserDao                        │
│  [Future: Firebase Firestore / Storage]             │
└─────────────────────────────────────────────────────┘
```

### Why MVVM?
- Activity/Fragment only handles UI events and observes state — no business logic
- ViewModel survives screen rotations (e.g., camera capture mid-rotation)
- Repository abstracts data source — easy to add Firebase later without changing UI

---

## 8. Tech Stack

| Feature          | Technology                         | Notes                                    |
|------------------|------------------------------------|------------------------------------------|
| Language         | Kotlin                             | 100% Kotlin, no Java                     |
| UI               | XML Layouts                        | ConstraintLayout, CardView, RecyclerView |
| Navigation       | Explicit Intents                   | Activity-to-Activity navigation          |
| Architecture     | MVVM + Repository                  | LiveData / StateFlow                     |
| Camera           | CameraX                            | `androidx.camera:camera-camera2`         |
| Location         | FusedLocationProviderClient        | `com.google.android.gms:play-services-location` |
| Local Database   | Room DB                            | `androidx.room`                          |
| Async            | Kotlin Coroutines                  | `viewModelScope.launch { ... }`          |
| Image Loading    | Glide                              | Loading images from URI into ImageView   |
| DI (optional)    | Manual / Hilt                      | Hilt recommended for cleaner code        |
| Notifications    | NotificationManager (optional)     | Status change alerts                     |
| Maps (bonus)     | OpenStreetMap via OSMDroid          | No API key needed                        |
| Firebase (bonus) | Firestore + Firebase Storage       | Remote backup & sync                     |

### Key Gradle Dependencies

```groovy
// build.gradle (app)
dependencies {
    // Room
    implementation "androidx.room:room-runtime:2.6.1"
    implementation "androidx.room:room-ktx:2.6.1"
    kapt "androidx.room:room-compiler:2.6.1"

    // CameraX
    implementation "androidx.camera:camera-core:1.3.1"
    implementation "androidx.camera:camera-camera2:1.3.1"
    implementation "androidx.camera:camera-lifecycle:1.3.1"
    implementation "androidx.camera:camera-view:1.3.1"

    // Location
    implementation "com.google.android.gms:play-services-location:21.1.0"

    // Coroutines
    implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"
    implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0"
    implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.7.0"

    // Image Loading
    implementation "com.github.bumptech.glide:glide:4.16.0"

    // Material Design
    implementation "com.google.android.material:material:1.11.0"
}
```

---

## 9. Feature Roadmap

### 🔹 Basic (Must-Have — Build First)

- [x] Splash Screen with animation
- [x] Login / Sign Up with Room DB
- [x] Session persistence (stay logged in)
- [x] Dashboard with RecyclerView complaint list
- [x] Camera capture with CameraX
- [x] GPS location fetch
- [x] Issue type selection (Pothole / Streetlight / Garbage)
- [x] Submit report → save to Room DB
- [x] Generate unique Ticket ID

### 🔸 Intermediate (Build Second)

- [x] Status Screen with 3-step progress indicator
- [x] Status update (Pending → In Progress → Resolved)
- [x] Profile screen with logout
- [x] Feed screen with static impact stats
- [x] Bottom navigation with 3 tabs
- [x] FAB (Floating Action Button) for new report

### 🔷 Advanced / Bonus (Build Last)

- [ ] Map view using OSMDroid (OpenStreetMap — no API key required)
- [ ] Local notifications when status changes
- [ ] Firebase Firestore sync (cloud backup)
- [ ] Firebase Storage for images
- [ ] GenAI auto-detect issue type from photo (ML Kit or API call)
- [ ] Admin view for status management
- [ ] Share ticket via SMS/WhatsApp

---

## 10. Project Structure

```
app/
└── src/main/
    ├── java/com/nammaraste/reporter/
    │   ├── data/
    │   │   ├── db/
    │   │   │   ├── AppDatabase.kt
    │   │   │   ├── dao/
    │   │   │   │   ├── ComplaintDao.kt
    │   │   │   │   └── UserDao.kt
    │   │   │   └── entity/
    │   │   │       ├── Complaint.kt
    │   │   │       └── User.kt
    │   │   └── repository/
    │   │       ├── ComplaintRepository.kt
    │   │       └── UserRepository.kt
    │   │
    │   ├── ui/
    │   │   ├── splash/
    │   │   │   └── SplashActivity.kt
    │   │   ├── auth/
    │   │   │   ├── LoginActivity.kt
    │   │   │   └── AuthViewModel.kt
    │   │   ├── dashboard/
    │   │   │   ├── DashboardActivity.kt     ← hosts BottomNav + FAB
    │   │   │   ├── ComplaintAdapter.kt
    │   │   │   └── DashboardViewModel.kt
    │   │   ├── report/
    │   │   │   ├── ReportIssueActivity.kt
    │   │   │   └── ReportViewModel.kt
    │   │   ├── detail/
    │   │   │   └── ComplaintDetailActivity.kt
    │   │   ├── feed/
    │   │   │   └── FeedFragment.kt          ← or FeedActivity
    │   │   └── profile/
    │   │       └── ProfileFragment.kt
    │   │
    │   ├── util/
    │   │   ├── SessionManager.kt            ← SharedPreferences login state
    │   │   ├── TicketIdGenerator.kt         ← NR-YYYYMMDD-XXXXX logic
    │   │   ├── PermissionUtils.kt
    │   │   └── DateUtils.kt
    │   │
    │   └── NammaRasteApp.kt                 ← Application class (DB init)
    │
    └── res/
        ├── layout/
        │   ├── activity_splash.xml
        │   ├── activity_login.xml
        │   ├── activity_dashboard.xml
        │   ├── activity_report_issue.xml
        │   ├── activity_complaint_detail.xml
        │   ├── fragment_feed.xml
        │   ├── fragment_profile.xml
        │   └── item_complaint_card.xml
        ├── drawable/
        │   ├── ic_pothole.xml
        │   ├── ic_streetlight.xml
        │   ├── ic_garbage.xml
        │   └── app_logo.xml
        ├── menu/
        │   └── bottom_nav_menu.xml
        └── values/
            ├── colors.xml
            ├── strings.xml
            └── themes.xml
```

---

## 11. Key Implementation Notes

### 11.1 Session Management (`SessionManager.kt`)

```kotlin
class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("namma_raste_prefs", Context.MODE_PRIVATE)

    fun saveLoginSession(userId: Long) {
        prefs.edit()
            .putBoolean("is_logged_in", true)
            .putLong("user_id", userId)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)
    fun getUserId(): Long = prefs.getLong("user_id", -1L)

    fun logout() {
        prefs.edit().clear().apply()
    }
}
```

### 11.2 Ticket ID Generation (`TicketIdGenerator.kt`)

```kotlin
object TicketIdGenerator {
    fun generate(autoId: Long): String {
        val date = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
        val paddedId = autoId.toString().padStart(5, '0')
        return "NR-$date-$paddedId"
    }
}
// Usage: TicketIdGenerator.generate(complaint.id)  →  "NR-20240601-00042"
```

### 11.3 CameraX Setup (key snippet)

```kotlin
private fun startCamera() {
    val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
    cameraProviderFuture.addListener({
        val cameraProvider = cameraProviderFuture.get()
        val preview = Preview.Builder().build()
            .also { it.setSurfaceProvider(binding.previewView.surfaceProvider) }

        imageCapture = ImageCapture.Builder().build()

        cameraProvider.bindToLifecycle(
            this, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageCapture
        )
    }, ContextCompat.getMainExecutor(this))
}

private fun takePhoto() {
    val file = File(externalMediaDirs.first(), "${System.currentTimeMillis()}.jpg")
    val outputOptions = ImageCapture.OutputFileOptions.Builder(file).build()

    imageCapture.takePicture(outputOptions, executor, object : ImageCapture.OnImageSavedCallback {
        override fun onImageSaved(output: ImageCapture.OutputFileResults) {
            capturedImageUri = Uri.fromFile(file)
            runOnUiThread { binding.previewImage.setImageURI(capturedImageUri) }
        }
        override fun onError(exc: ImageCaptureException) { /* handle */ }
    })
}
```

### 11.4 Location Fetch

```kotlin
private fun fetchLocation() {
    if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
        != PackageManager.PERMISSION_GRANTED) {
        ActivityCompat.requestPermissions(this,
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), LOCATION_PERMISSION_CODE)
        return
    }
    fusedLocationClient.lastLocation.addOnSuccessListener { location ->
        location?.let {
            latitude = it.latitude
            longitude = it.longitude
            binding.tvLocation.text = "📍 ${String.format("%.4f", latitude)}, ${String.format("%.4f", longitude)}"
        }
    }
}
```

### 11.5 AndroidManifest.xml Permissions Required

```xml
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE"
    android:maxSdkVersion="28" />
<uses-permission android:name="android.permission.INTERNET" />
<!-- For notifications (optional) -->
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

### 11.6 ViewModel + Repository Pattern Example

```kotlin
// ComplaintRepository.kt
class ComplaintRepository(private val dao: ComplaintDao) {
    fun getAllComplaints(userId: Long): Flow<List<Complaint>> = dao.getAllComplaints(userId)

    suspend fun insertComplaint(complaint: Complaint): Long = dao.insertComplaint(complaint)

    suspend fun updateStatus(id: Long, status: String) = dao.updateStatus(id, status)
}

// DashboardViewModel.kt
class DashboardViewModel(private val repo: ComplaintRepository) : ViewModel() {
    fun getComplaints(userId: Long): LiveData<List<Complaint>> =
        repo.getAllComplaints(userId).asLiveData()

    fun submitComplaint(complaint: Complaint) = viewModelScope.launch {
        repo.insertComplaint(complaint)
    }
}
```

---

## 12. UI Design Guidelines

### Color Palette

```xml
<!-- res/values/colors.xml -->
<color name="primary">#1B5E20</color>          <!-- Deep green — civic/nature feel -->
<color name="primary_variant">#2E7D32</color>
<color name="accent">#FF6F00</color>            <!-- Amber — alert/attention -->
<color name="status_pending">#FFA000</color>    <!-- Yellow -->
<color name="status_in_progress">#1565C0</color><!-- Blue -->
<color name="status_resolved">#2E7D32</color>   <!-- Green -->
<color name="surface">#FFFFFF</color>
<color name="background">#F5F5F5</color>
<color name="text_primary">#212121</color>
<color name="text_secondary">#757575</color>
```

### Design Principles

- Use **MaterialCardView** for all complaint cards (`cardCornerRadius="12dp"`, `cardElevation="4dp"`)
- Use **Material Chip** for status labels with color-coded backgrounds
- Keep **8dp / 16dp spacing** consistently
- Use vector icons from Material Icons library: `ic_camera_alt`, `ic_location_on`, `ic_warning`, `ic_check_circle`
- Typography: `MaterialTheme` text styles — `titleLarge`, `bodyMedium`, `labelSmall`
- Avoid custom fonts — stick to default Roboto for clean, system-native feel

### RecyclerView Item Layout Guidelines

```
Card height: wrap_content (min ~100dp)
Image thumbnail: 80dp × 80dp, rounded corners 8dp
Issue type: Bold, 14sp
Location: Gray, 12sp, 1 line max
Status chip: Compact, colored background
Timestamp: Gray, 11sp, right-aligned
```

---

## 13. Success Criteria

| # | Criteria |
|---|----------|
| 1 | A report is generated and saved to Room DB in **under 3 taps** |
| 2 | Every report gets a **unique, non-repeating Ticket ID** |
| 3 | Camera preview does **not lag or distort** on mid-range devices (tested on Android 8+) |
| 4 | User stays logged in across app restarts until explicit logout |
| 5 | All code follows standard **Kotlin naming conventions** |
| 6 | App does not crash on location permission denial — graceful fallback |
| 7 | RecyclerView scrolls smoothly with 50+ items |
| 8 | Status screen clearly shows current state in the 3-step progress bar |

---

## 14. Impact Goals

| Goal | Description |
|------|-------------|
| 🛡️ Safe Mobility | Reduce road accidents by enabling faster infrastructure repairs |
| 🏙️ Smart Cities | Build a digital feedback loop for public works — citizens → authorities |
| ⏱️ Efficiency | Save government man-hours by providing exact GPS coordinates of faults |
| 📊 Data-Driven | Enable local bodies to prioritize repairs based on report density |
| 🤝 Citizen Empowerment | Give every citizen a voice and a reference number |

---

## Notes for GenAI-Assisted Development

When using GenAI tools (ChatGPT, Claude, Gemini, Copilot) to build this project:

1. **Always provide this README as context** at the start of each session
2. **Request one file/feature at a time** — e.g., "Generate `ComplaintDao.kt` based on the schema in section 6"
3. **Specify the exact tech versions** — Room 2.6.1, CameraX 1.3.1 etc. to avoid outdated code
4. **Ask for Kotlin coroutines** — not Java threads or AsyncTask
5. **Request XML layouts separately** from Kotlin files
6. **Test each feature independently** before combining: Room → Camera → Location → Full Flow
7. **Use this README's code snippets** as a reference to verify generated code is consistent

---

*Last updated: June 2024 | MindMatrix VTU Internship Program | Project #82*
