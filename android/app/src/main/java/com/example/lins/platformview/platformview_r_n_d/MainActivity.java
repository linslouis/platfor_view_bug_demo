/**
 * MainActivity for Platform View Bug Demonstration App
 * 
 * This class serves as the main entry point for the Android side of the Flutter application.
 * It extends FlutterActivity and handles the integration between Flutter and native Android
 * platform views, specifically managing video player functionality through SurfaceView.
 * 
 * Key responsibilities:
 * - Configure the Flutter engine with necessary plugins
 * - Set up method channel communication between Flutter and Android
 * - Handle resize commands from the Flutter UI
 * - Register the SurfaceView plugin for video playback
 * 
 * @author Lins Louis
 * @version 1.0
 * @since 2024
 */
package com.example.lins.platformview.platformview_r_n_d;

import androidx.annotation.NonNull;
import com.example.lins.platformview.platformview_r_n_d.plugin.SurfaceViewPlugin;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.GeneratedPluginRegistrant;

/**
 * Main Activity class that bridges Flutter UI with Android native functionality
 * 
 * This activity is responsible for:
 * - Initializing the Flutter engine
 * - Registering platform view plugins
 * - Handling method channel communications
 * - Processing video player resize requests
 */
public class MainActivity extends FlutterActivity {

    /**
     * Method channel identifier for communication between Flutter and Android
     * 
     * This channel is used to send commands from Flutter to Android,
     * particularly for video player control operations like resizing.
     */
    private static final String CHANNEL = "com.example.lins.platformview/video";

    /**
     * Configures the Flutter engine with necessary plugins and method channels
     * 
     * This method is called during the Flutter engine initialization process.
     * It sets up:
     * - Generated plugin registrations
     * - Custom SurfaceView plugin for video playback
     * - Method channel for Flutter-to-Android communication
     * 
     * @param flutterEngine The Flutter engine instance to configure
     */
    @Override
    public void configureFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        super.configureFlutterEngine(flutterEngine);
        
        // Register all generated plugins (standard Flutter plugins)
        GeneratedPluginRegistrant.registerWith(flutterEngine);
        
        // Register our custom SurfaceView plugin for video playback
        flutterEngine.getPlugins().add(new SurfaceViewPlugin());

        // Set up method channel for handling commands from Flutter
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL)
                .setMethodCallHandler(
                        /**
                         * Handles method calls from Flutter
                         * 
                         * @param call The method call containing the method name and arguments
                         * @param result Callback to send results back to Flutter
                         */
                        (call, result) -> {
                            // Handle resize command from Flutter
                            if (call.method.equals("resize")) {
                                // Extract height parameter from the method call
                                Number height = call.argument("height");
                                
                                if (height != null) {
                                    // Convert the height to integer for processing
                                    int heightInt = height.intValue();
                                    
                                    // Log the resize operation for debugging
                                    System.out.println("Resizing SurfaceView to height: " + heightInt);
                                    
                                    // TODO: Implement actual resize logic for the video player
                                    // This could involve updating the SurfaceView dimensions
                                    // or communicating with the AndroidSurfaceView instance
                                    
                                    // Acknowledge successful processing to Flutter
                                    result.success(null);
                                } else {
                                    // Return error if height parameter is missing or invalid
                                    result.error("INVALID_ARGUMENT", 
                                               "Argument 'height' is null or missing", 
                                               null);
                                }
                            } else {
                                // Handle unknown method calls
                                result.notImplemented();
                            }
                        }
                );
    }
}
