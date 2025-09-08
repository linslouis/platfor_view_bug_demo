/**
 * SurfaceViewPlugin - Flutter Plugin for Video Platform Views
 * 
 * This plugin class serves as the bridge between Flutter and the native Android
 * video player implementation. It registers the platform view factory that creates
 * AndroidSurfaceView instances when Flutter requests them through AndroidView widgets.
 * 
 * The plugin follows Flutter's plugin architecture pattern by implementing
 * FlutterPlugin interface and handling engine lifecycle events.
 * 
 * Key Responsibilities:
 * - Register the SurfaceView platform view factory with Flutter
 * - Manage plugin lifecycle (attachment and detachment)
 * - Provide the communication channel for platform view creation
 * 
 * @author Lins Louis
 * @version 1.0
 * @since 2024
 */
package com.example.lins.platformview.platformview_r_n_d.plugin;

import androidx.annotation.NonNull;

import com.example.lins.platformview.platformview_r_n_d.factory.SurfaceVIewFactory;

import io.flutter.embedding.engine.plugins.FlutterPlugin;

/**
 * Flutter plugin that provides video platform view functionality
 * 
 * This plugin enables Flutter applications to embed native Android video players
 * through the platform view mechanism. It registers a factory that creates
 * AndroidSurfaceView instances on demand.
 */
public class SurfaceViewPlugin implements FlutterPlugin {
    
    /** Platform view type identifier used by Flutter to request video player views */
    private static final String VIEW_TYPE = "lins.platform.learn/VideoPlayer";
    
    /**
     * Called when the plugin is attached to the Flutter engine
     * 
     * This method is invoked during the Flutter engine initialization process.
     * It registers the platform view factory that will be used to create
     * AndroidSurfaceView instances when Flutter requests them.
     * 
     * The registration associates the view type identifier with the factory,
     * allowing Flutter's AndroidView widgets to create native video players
     * by specifying the viewType parameter.
     * 
     * @param binding The Flutter plugin binding containing engine references
     */
    @Override
    public void onAttachedToEngine(@NonNull FlutterPluginBinding binding) {
        // Register the SurfaceView factory with the platform view registry
        // This enables Flutter to create AndroidSurfaceView instances through AndroidView widgets
        binding.getPlatformViewRegistry().registerViewFactory(
            VIEW_TYPE, 
            new SurfaceVIewFactory(binding.getBinaryMessenger())
        );
    }

    /**
     * Called when the plugin is detached from the Flutter engine
     * 
     * This method is invoked when the Flutter engine is being destroyed
     * or when the plugin is being unregistered. It provides an opportunity
     * to clean up any resources or listeners that were set up during attachment.
     * 
     * Currently, no cleanup is required as the platform view registry
     * handles factory cleanup automatically.
     * 
     * @param binding The Flutter plugin binding being detached
     */
    @Override
    public void onDetachedFromEngine(@NonNull FlutterPluginBinding binding) {
        // No explicit cleanup needed as platform view registry handles factory cleanup
        // This method is kept for future extensibility if cleanup becomes necessary
    }
}
