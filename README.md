# CalcHelper

A simple, easy-to-use calculator application for Android, built with Kotlin.

## Features

- **Basic arithmetic operations**: Addition, subtraction, multiplication, and division
- **Percentage calculation**: Quick percentage calculations
- **Decimal support**: Perform calculations with decimal numbers
- **Delete function**: Remove last digit entered
- **Clear function**: Clear all inputs and start fresh
- **Toggle sign**: Change between positive and negative numbers
- **Modern UI**: Clean, dark-themed interface for comfortable daily use

## Screenshots

The calculator features a modern dark theme with:
- Large, easy-to-read display
- Color-coded buttons (orange for operators, green for equals)
- Portrait orientation optimized layout

## Requirements

- Android Studio Arctic Fox (2020.3.1) or later
- Android SDK 24 or higher (Android 7.0+)
- Kotlin 1.9.0
- Gradle 8.0

## Installation

### Opening in Android Studio

1. Clone this repository:
   ```bash
   git clone https://github.com/muhamadfachrulzaini/CalcHelper.git
   ```

2. Open Android Studio

3. Click on "Open an Existing Project"

4. Navigate to the cloned `CalcHelper` directory and select it

5. Wait for Gradle to sync and build the project

6. Connect an Android device or start an emulator

7. Click the "Run" button or press `Shift + F10`

### Building the APK

To build a release APK:

1. In Android Studio, go to `Build` > `Build Bundle(s) / APK(s)` > `Build APK(s)`

2. Once built, click on "locate" in the notification to find your APK

3. The APK will be located at: `app/build/outputs/apk/debug/app-debug.apk`

## Project Structure

```
CalcHelper/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/calchelper/app/
│   │       │   └── MainActivity.kt          # Main calculator logic
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml    # UI layout
│   │       │   ├── values/
│   │       │   │   ├── colors.xml           # Color definitions
│   │       │   │   ├── strings.xml          # String resources
│   │       │   │   └── themes.xml           # App themes
│   │       │   └── drawable/                # App icons
│   │       └── AndroidManifest.xml          # App manifest
│   └── build.gradle.kts                     # App-level build config
├── build.gradle.kts                         # Project-level build config
├── settings.gradle.kts                      # Project settings
└── README.md
```

## Usage

The calculator supports the following operations:

- **Number Input**: Tap any number (0-9) to input
- **Operators**: Use +, -, ×, ÷ for basic arithmetic
- **Decimal Point**: Tap "." to add decimal numbers
- **Equals**: Tap "=" to calculate the result
- **Clear**: Tap "C" to clear everything
- **Delete**: Tap "DEL" to remove the last digit
- **Percentage**: Tap "%" to convert the current number to percentage
- **Plus/Minus**: Tap "+/-" to toggle between positive and negative

## Technical Details

### MainActivity.kt

The main activity handles all calculator logic including:
- Number input processing
- Operator handling
- Calculation execution
- Display formatting
- Error handling (e.g., division by zero)

### UI Design

- Built with Material Design components
- Uses ConstraintLayout and LinearLayout for responsive design
- Custom button styles for consistent appearance
- Dark theme optimized for reduced eye strain

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is open source and available for personal and educational use.

## Author

Created with Kotlin for Android
