/// Flutter Platform View Bug Demonstration App
/// 
/// This application demonstrates the integration of Android platform views
/// with Flutter, specifically showcasing a video player implementation
/// using SurfaceView and MediaPlayer on the Android side.
/// 
/// The app allows users to:
/// - View a streaming video through an Android SurfaceView
/// - Dynamically resize the video player height
/// - Interact between Flutter and native Android code
/// 
/// Author: Lins Louis
/// Purpose: Platform view integration testing and bug reproduction

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

/// Entry point of the Flutter application
/// 
/// Initializes and runs the MyApp widget which serves as the root
/// of the application widget tree.
void main() {
  runApp(const MyApp());
}

/// Root application widget that manages the overall app state
/// 
/// This StatefulWidget serves as the main container for the platform view
/// demonstration, handling the communication between Flutter and the
/// native Android video player implementation.
class MyApp extends StatefulWidget {
  /// Creates a MyApp widget
  /// 
  /// [key] is an optional parameter for widget identification
  const MyApp({Key? key}) : super(key: key);

  @override
  State<MyApp> createState() => _MyAppState();
}

/// State class for MyApp that manages video player interactions
/// 
/// This class handles:
/// - Communication with native Android code through MethodChannel
/// - Dynamic resizing of the video player
/// - UI state management for the video player height
class _MyAppState extends State<MyApp> {
  /// Method channel for communicating with native Android code
  /// 
  /// Channel name: 'com.example.lins.platformview/video'
  /// Used to send resize commands to the native video player
  static const platform = MethodChannel('com.example.lins.platformview/video');
  
  /// Current height of the video player in logical pixels
  /// 
  /// Initial value is set to 300.0 pixels
  /// This value is increased by 50 pixels each time the resize button is pressed
  double heightValue = 300;

  /// Builds the main UI of the application
  /// 
  /// Creates a MaterialApp with:
  /// - An AppBar with the application title
  /// - A Column containing the video player and control button
  /// - An AndroidView that displays the native video player
  /// - An ElevatedButton for resizing the video player
  /// 
  /// Returns: Widget tree representing the complete UI
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Platform View Bug Demo',
      home: Scaffold(
        /// Main content area containing video player and controls
        body: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            /// Container for the Android platform view (video player)
            /// 
            /// The SizedBox constrains the height of the video player
            /// and the AndroidView embeds the native Android SurfaceView
            SizedBox(
              height: heightValue,
              child: const AndroidView(
                /// View type identifier that matches the native Android
                /// factory registration in SurfaceViewFactory.java
                viewType: 'lins.platform.learn/VideoPlayer',
              ),
            ),
            
            /// Spacing between video player and button
            const SizedBox(height: 20),
            
            /// Button to increase the video player height
            /// 
            /// When pressed:
            /// 1. Increases heightValue by 50 pixels
            /// 2. Triggers a UI rebuild with setState()
            /// 3. Sends resize command to native Android code via MethodChannel
            ElevatedButton(
              onPressed: () async {
                setState(() {
                  heightValue += 50; // Increase height by 50 pixels
                });
                
                try {
                  // Send resize command to native Android code
                  await platform.invokeMethod('resize', {'height': heightValue});
                } catch (e) {
                  // Handle any platform channel communication errors
                  debugPrint('Error communicating with native code: $e');
                }
              },
              child: const Text('Increase Height'),
            ),
          ],
        ),
        
        /// Application bar with title
        appBar: AppBar(
          title: const Text('Platform View Bug Demo'),
          backgroundColor: Theme.of(context).colorScheme.inversePrimary,
        ),
      ),
    );
  }
}
