# Button Code App

A comprehensive Android application that captures and displays all button presses, key events, and touch interactions in real-time. Perfect for learning Android input event handling, debugging hardware buttons, or understanding key codes for game/app development.

![Platform](https://img.shields.io/badge/platform-Android-green.svg)
![API](https://img.shields.io/badge/API-21%2B-brightgreen.svg)
![Language](https://img.shields.io/badge/language-Java-orange.svg)

## Features

### 🎯 Comprehensive Event Detection
- **Hardware Buttons**: Volume Up/Down, Back, Menu, Camera
- **Keyboard Keys**: All alphanumeric keys, function keys, modifiers
- **Touch Events**: Tap, drag, and move with precise coordinates

### 📊 Real-Time Display
- **Latest Event Card**: Large, prominent display of the most recent event
- **Event History**: Scrollable list showing up to 100 recent events
- **Color-Coded Events**:
  - 🔵 Blue: Hardware buttons
  - 🟢 Green: Keyboard keys
  - 🟠 Orange: Touch events

### 📝 Detailed Event Information
Each event shows:
- Event type (HARDWARE/KEYBOARD/TOUCH)
- Key code number
- Human-readable key name (e.g., "VOLUME_UP")
- Action (DOWN/UP/MOVE)
- Precise timestamp (HH:mm:ss.SSS)
- Extra info (coordinates for touch events)

### 🛠️ User Controls
- **Clear History**: Floating action button to reset all events
- **Auto-Scroll**: Automatically scrolls to show the latest event
- **Touch Throttling**: MOVE events limited to 100ms intervals to prevent UI flooding

## Technical Details

### Architecture
- **Single Activity**: Simplified architecture without fragments
- **Event Interception**: Uses `dispatchKeyEvent()` and `dispatchTouchEvent()` for comprehensive event capture
- **RecyclerView**: Efficient scrolling with ViewHolder pattern
- **View Binding**: Type-safe view access
- **Material Components**: Modern UI with MaterialToolbar, CardView, and FAB

### Event Handling
```java
@Override
public boolean dispatchKeyEvent(KeyEvent event) {
    logKeyEvent(event);  // Capture event details
    return super.dispatchKeyEvent(event);  // Pass to system
}

@Override
public boolean dispatchTouchEvent(MotionEvent event) {
    logTouchEvent(event);  // Capture touch coordinates
    return super.dispatchTouchEvent(event);  // Continue processing
}
```

### Key Components

#### EventInfo.java
Data model storing event details:
- Event type, code, name
- Action (DOWN/UP/MOVE)
- Timestamp
- Extra info (coordinates, etc.)

#### EventAdapter.java
RecyclerView adapter with:
- Dynamic color coding
- Timestamp formatting
- Conditional visibility for extra info

#### MainActivity.java
Main activity handling:
- Event dispatch interception
- History management (100-item limit)
- UI updates and scrolling

## Requirements

- **Android Version**: 5.0 (Lollipop) or higher (API 21+)
- **Target SDK**: Android 13 (API 36)
- **Build Tools**: Gradle 9.1.0
- **Language**: Java 11

## Building the App

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK with API 21-36 installed
- Java 11 JDK

### Build Commands

#### Using Android Studio
1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Click **Run** or press `Shift+F10`

#### Using Command Line

**Build APK:**
```bash
./gradlew assembleDebug
```

**Install on connected device:**
```bash
./gradlew installDebug
```

**Build and install:**
```bash
./gradlew assembleDebug installDebug
```

**Launch app:**
```bash
adb shell am start -n com.example.testapp/.MainActivity
```

### Quick Install Script
A convenience script is provided:
```bash
./run-app.sh
```

## Installation

### Option 1: Build from Source
Follow the build instructions above.

### Option 2: Install Pre-built APK
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Usage

1. **Launch the app** on your Android device
2. **Press any button** (Volume, Back, etc.) to see hardware events
3. **Tap or drag** on the screen to see touch events
4. **Connect a keyboard** and type to see keyboard events
5. **View event history** by scrolling down
6. **Clear history** by tapping the trash icon (FAB)

### Supported Events

#### Hardware Buttons
- ✅ Volume Up (Code: 24)
- ✅ Volume Down (Code: 25)
- ✅ Back (Code: 4)
- ✅ Menu (Code: 82)
- ✅ Camera (Code: 27)
- ❌ Power (System-restricted)
- ❌ Home (Security-restricted)

#### Keyboard Keys
- ✅ A-Z (Codes: 29-54)
- ✅ 0-9 (Codes: 7-16)
- ✅ Space (Code: 62)
- ✅ Enter (Code: 66)
- ✅ Backspace (Code: 67)
- ✅ Tab (Code: 61)
- ✅ Function keys and modifiers

#### Touch Events
- ✅ ACTION_DOWN (Tap start)
- ✅ ACTION_UP (Tap end)
- ✅ ACTION_MOVE (Drag/swipe)
- ✅ ACTION_CANCEL (Gesture cancelled)

## Limitations

### System Restrictions
- **Power Button**: Cannot be captured (system-level restriction)
- **Home Button**: Cannot be captured (security restriction on modern Android)
- **Recent Apps**: System-handled, not interceptable

### Event Throttling
- **Touch MOVE**: Limited to 1 event per 100ms to prevent UI flooding
- **History Size**: Maximum 100 events stored

## Project Structure

```
testapp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/testapp/
│   │       │   ├── MainActivity.java       # Main activity with event handling
│   │       │   ├── EventInfo.java         # Event data model
│   │       │   └── EventAdapter.java      # RecyclerView adapter
│   │       └── res/
│   │           ├── layout/
│   │           │   ├── activity_main.xml  # Main UI layout
│   │           │   └── item_event.xml     # Event item layout
│   │           ├── values/
│   │           │   ├── colors.xml         # Color definitions
│   │           │   └── strings.xml        # App strings
│   │           └── menu/
│   │               └── menu_main.xml      # App menu
│   └── build.gradle.kts                   # App build configuration
├── gradle/
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── run-app.sh                             # Quick install script
└── README.md                              # This file
```

## Dependencies

```kotlin
dependencies {
    implementation(libs.appcompat)           // AppCompat library
    implementation(libs.material)            // Material Design components
    implementation(libs.constraintlayout)    // ConstraintLayout
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
```

## Compatibility

### API Level Support
- **Minimum SDK**: 21 (Android 5.0 Lollipop)
- **Target SDK**: 36 (Android 13+)
- **Compile SDK**: 36

### Device Compatibility
- ✅ Phones (all screen sizes)
- ✅ Tablets
- ✅ Emulators
- ✅ Physical keyboards supported
- ✅ All CPU architectures (armeabi-v7a, arm64-v8a, x86, x86_64)

## Troubleshooting

### Build Issues

**Problem**: Gradle sync fails
```bash
# Solution: Clean and rebuild
./gradlew clean assembleDebug
```

**Problem**: Android Studio deployment fails
```bash
# Solution: Use command-line installation
./gradlew installDebug
```

### Runtime Issues

**Problem**: App crashes on launch
```bash
# Check logcat for errors
adb logcat | grep testapp
```

**Problem**: Events not appearing
- Ensure the app is in focus
- Check that volume/button is not disabled
- Try restarting the app

**Problem**: Touch events flooding the UI
- MOVE events are throttled to 100ms intervals
- Adjust throttle delay in `MainActivity.java` line 95 if needed

## Development

### Code Style
- Java 11 syntax
- Material Design guidelines
- View Binding for type-safe view access
- No deprecated APIs used

### Adding New Features

**To capture additional event types:**
1. Extend `EventInfo` model with new fields
2. Add detection logic in `MainActivity`
3. Update `EventAdapter` to display new information
4. Add color coding in `colors.xml`

**To modify event history size:**
```java
// In MainActivity.java, line 119
if (eventHistory.size() >= 100) {  // Change 100 to desired size
```

**To adjust touch throttling:**
```java
// In MainActivity.java, line 95
if (currentTime - lastTouchMoveTime < 100) {  // Change 100ms delay
```

## Contributing

This is a learning/demonstration project. Feel free to:
- Fork and modify for your needs
- Use as a reference for Android input handling
- Extend with additional features

## License

This project is provided as-is for educational and development purposes.

## Acknowledgments

- Built with Android Studio
- Uses Material Design Components
- Implements Android input event handling best practices

## Support

For issues or questions:
1. Check the Troubleshooting section
2. Review Android documentation on KeyEvent and MotionEvent
3. Check logcat for runtime errors

## Version History

### Version 1.0 (2026-02-11)
- Initial release
- Hardware button detection
- Keyboard key detection
- Touch event detection with coordinates
- Event history with 100-item limit
- Material Design UI
- Color-coded event types
- Real-time event display
- Touch move throttling
- API 21+ compatibility

---

**Built with ❤️ for Android developers and hardware enthusiasts**
