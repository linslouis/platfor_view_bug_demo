# Platform View Bug Demonstration App

A Flutter application that demonstrates the integration of Android platform views with video playback functionality using SurfaceView and MediaPlayer.

## Overview

This project showcases how to embed native Android views within Flutter applications using the platform view mechanism. The app features a video player implemented with Android's SurfaceView and MediaPlayer, which can be dynamically resized through Flutter UI controls.

## Features

- **Video Streaming**: Plays remote video content using Android's MediaPlayer
- **Platform View Integration**: Embeds native Android SurfaceView in Flutter UI
- **Dynamic Resizing**: Allows real-time adjustment of video player dimensions
- **Method Channel Communication**: Demonstrates Flutter-to-Android communication
- **Proper Resource Management**: Handles lifecycle events and resource cleanup

## Architecture

### Flutter Side (Dart)
- **main.dart**: Main application entry point with UI and method channel setup
- **AndroidView**: Flutter widget that embeds the native Android video player

### Android Side (Java)
- **MainActivity**: Main activity handling Flutter engine configuration and method channels
- **AndroidSurfaceView**: Custom platform view implementing video playback
- **SurfaceViewPlugin**: Flutter plugin for registering the platform view factory
- **SurfaceViewFactory**: Factory class for creating AndroidSurfaceView instances

## Technical Details

### Video Playback
- Uses Android's MediaPlayer for video streaming
- Streams "Big Buck Bunny" test video from Google's CDN
- Implements SurfaceView for hardware-accelerated video rendering
- Supports automatic looping and asynchronous preparation

### Platform View Integration
- Implements Flutter's PlatformView interface
- Handles surface lifecycle events (created, changed, destroyed)
- Manages MediaPlayer state transitions
- Provides proper resource cleanup on disposal

### Communication
- Method channel: `com.example.lins.platformview/video`
- Supports resize commands from Flutter to Android
- Error handling for invalid parameters and communication failures

## Getting Started

### Prerequisites
- Flutter SDK (3.0.0 or higher)
- Android SDK (API level 21 or higher)
- Android Studio or VS Code with Flutter extension

### Installation
1. Clone or download the project
2. Navigate to the project directory
3. Run `flutter pub get` to install dependencies
4. Connect an Android device or start an emulator
5. Run `flutter run` to launch the application

### Permissions
The app requires the following Android permissions:
- `INTERNET`: For streaming video content
- `READ_EXTERNAL_STORAGE`: For potential local media access
- `WRITE_EXTERNAL_STORAGE`: For potential media caching

## Usage

1. **Launch the app**: The video player will automatically start playing
2. **Resize video**: Tap the "Increase Height" button to make the video player taller
3. **Observe behavior**: Watch how the platform view responds to size changes

## Code Structure

```
lib/
└── main.dart                 # Flutter application entry point

android/app/src/main/java/com/example/lins/platformview/bug/
├── MainActivity.java         # Main Android activity
├── view/
│   └── AndroidSurfaceView.java    # Platform view implementation
├── plugin/
│   └── SurfaceViewPlugin.java     # Flutter plugin
└── factory/
    └── SurfaceViewFactory.java    # Platform view factory
```

## Key Classes

### Flutter (Dart)
- **MyApp**: Main application widget with video player and controls
- **_MyAppState**: State management for video player height and method channel communication

### Android (Java)
- **MainActivity**: Flutter engine configuration and method channel handling
- **AndroidSurfaceView**: Video player implementation with MediaPlayer and SurfaceView
- **SurfaceViewPlugin**: Plugin registration and lifecycle management
- **SurfaceViewFactory**: Platform view instantiation and configuration

## Testing

The application demonstrates several key concepts:
- Platform view embedding and lifecycle management
- Method channel communication between Flutter and Android
- Video streaming and surface rendering
- Dynamic UI updates and view resizing
- Proper resource management and cleanup

## Troubleshooting

### Common Issues
1. **Video not playing**: Check internet connection and permissions
2. **Build errors**: Ensure Android SDK and Flutter SDK are properly configured
3. **Platform view not showing**: Verify plugin registration in MainActivity

### Debug Information
The app logs detailed information to help with debugging:
- Surface lifecycle events
- MediaPlayer state changes
- Method channel communications
- Resize operations

## License

This project is for demonstration and educational purposes.

## Author

**Lins Louis**
- Purpose: Platform view integration testing and bug reproduction
- Version: 1.0
- Year: 2024
