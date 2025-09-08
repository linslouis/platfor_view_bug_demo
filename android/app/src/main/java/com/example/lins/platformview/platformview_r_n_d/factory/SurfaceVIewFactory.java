/**
 * SurfaceViewFactory - Platform View Factory for Video Player
 * 
 * This factory class is responsible for creating AndroidSurfaceView instances
 * when Flutter requests them through AndroidView widgets. It implements the
 * PlatformViewFactory interface required by Flutter's platform view system.
 * 
 * The factory pattern is used here to:
 * - Provide a standardized way to create platform views
 * - Handle view creation parameters and configuration
 * - Manage the communication channel between Flutter and native views
 * - Support dependency injection for messenger and other services
 * 
 * Key Features:
 * - Creates AndroidSurfaceView instances on demand
 * - Passes BinaryMessenger for potential communication needs
 * - Uses StandardMessageCodec for parameter serialization
 * - Supports view-specific arguments from Flutter
 * 
 * @author Lins Louis
 * @version 1.0
 * @since 2024
 */
package com.example.lins.platformview.platformview_r_n_d.factory;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.lins.platformview.platformview_r_n_d.view.AndroidSurfaceView;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;

/**
 * Factory class for creating AndroidSurfaceView platform view instances
 * 
 * This factory is registered with Flutter's platform view registry and is
 * called whenever a Flutter AndroidView widget requests a view of the
 * registered type. It handles the instantiation and initial configuration
 * of video player views.
 */
public class SurfaceVIewFactory extends PlatformViewFactory {
    
    /**
     * Binary messenger for communication between Flutter and native code
     * 
     * This messenger can be used by created platform views to establish
     * method channels or other communication mechanisms with the Flutter side.
     * It's passed to each AndroidSurfaceView instance during creation.
     */
    private final BinaryMessenger messenger;

    /**
     * Constructor for SurfaceViewFactory
     * 
     * Initializes the factory with the necessary communication infrastructure.
     * The StandardMessageCodec is used for serializing and deserializing
     * arguments passed from Flutter to the platform view.
     * 
     * @param messenger BinaryMessenger for Flutter-to-native communication
     */
    public SurfaceVIewFactory(BinaryMessenger messenger) {
        // Use StandardMessageCodec for handling creation arguments from Flutter
        super(StandardMessageCodec.INSTANCE);
        
        // Store the messenger for passing to created platform views
        this.messenger = messenger;
    }

    /**
     * Creates a new AndroidSurfaceView platform view instance
     * 
     * This method is called by Flutter whenever an AndroidView widget
     * requests a platform view of the registered type. It instantiates
     * a new AndroidSurfaceView with the provided context and parameters.
     * 
     * The creation process:
     * 1. Receives context and parameters from Flutter
     * 2. Creates new AndroidSurfaceView instance
     * 3. Passes messenger for potential communication needs
     * 4. Returns the view to Flutter for embedding
     * 
     * @param context Android context for the platform view
     * @param viewId Unique identifier for this view instance
     * @param args Optional arguments passed from Flutter (currently unused)
     * @return A new AndroidSurfaceView instance ready for use
     */
    @NonNull
    @Override
    public PlatformView create(@Nullable Context context, int viewId, @Nullable Object args) {
        // Create and return a new AndroidSurfaceView instance
        // Note: The parameters are intentionally passed in a specific order
        // to match the AndroidSurfaceView constructor signature
        return new AndroidSurfaceView(context, messenger, args);
    }
}
