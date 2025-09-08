/**
 * AndroidSurfaceView - Custom Platform View Implementation
 * 
 * This class implements a custom Android platform view that integrates a video player
 * with Flutter using SurfaceView and MediaPlayer. It serves as the bridge between
 * Flutter's AndroidView widget and the native Android video playback functionality.
 * 
 * Key Features:
 * - Streams video content from a remote URL
 * - Handles surface lifecycle events (created, changed, destroyed)
 * - Manages MediaPlayer state and playback
 * - Provides automatic video looping
 * - Proper resource cleanup when disposed
 * 
 * @author Lins Louis
 * @version 1.0
 * @since 2024
 */
package com.example.lins.platformview.platformview_r_n_d.view;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.lins.platformview.platformview_r_n_d.R;

import java.io.IOException;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformView;

/**
 * Custom platform view that displays video content using Android's SurfaceView and MediaPlayer
 * 
 * This class implements both PlatformView (for Flutter integration) and SurfaceHolder.Callback
 * (for handling surface lifecycle events). It manages the complete video playback pipeline
 * from initialization to disposal.
 */
public class AndroidSurfaceView implements PlatformView, SurfaceHolder.Callback {
    
    /** Log tag for debugging and error tracking */
    private static final String TAG = "VideoSurfaceViewPluginTest";
    
    /** Sample video URL - Big Buck Bunny from Google's test video collection */
    private static final String VIDEO_URL = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
    
    /** Android context for accessing system services and resources */
    private final Context context;
    
    /** Root container view that holds the SurfaceView */
    private LinearLayout rootView;
    
    /** SurfaceView component for video rendering */
    private SurfaceView surfaceView;
    
    /** MediaPlayer instance for video playback control */
    private final MediaPlayer mediaPlayer;

    /**
     * Constructor for AndroidSurfaceView
     * 
     * Initializes the video player and sets up the view hierarchy.
     * This constructor is called by the platform view factory when
     * Flutter creates an AndroidView widget.
     * 
     * @param context Android context for accessing system resources
     * @param viewId Binary messenger for potential future communication (currently unused)
     * @param args Optional arguments passed from Flutter (currently unused)
     */
    public AndroidSurfaceView(Context context, BinaryMessenger viewId, Object args) {
        this.context = context;
        
        // Initialize MediaPlayer for video playback
        mediaPlayer = new MediaPlayer();
        
        // Set up the video player with remote content
        initializeMediaPlayer();
        
        // Create and configure the view hierarchy
        initializeView();
    }

    /**
     * Initializes and configures the MediaPlayer for video streaming
     * 
     * This method:
     * - Sets the video data source to a remote URL
     * - Configures asynchronous preparation for smooth loading
     * - Sets up auto-play when preparation is complete
     * - Enables video looping for continuous playback
     * 
     * The video used is "Big Buck Bunny", a popular open-source test video
     * that's commonly used for streaming and playback testing.
     */
    private void initializeMediaPlayer() {
        try {
            // Set the video source to the remote URL
            mediaPlayer.setDataSource(context, Uri.parse(VIDEO_URL));
            
            // Prepare the media player asynchronously to avoid blocking the UI thread
            mediaPlayer.prepareAsync();
            
            // Auto-start playback when the media is prepared
            mediaPlayer.setOnPreparedListener(MediaPlayer::start);
            
            // Enable looping for continuous video playback
            mediaPlayer.setLooping(true);
            
        } catch (IOException e) {
            // Log any errors that occur during media player initialization
            Log.e(TAG, "Error initializing MediaPlayer", e);
            e.printStackTrace();
        }
    }

    /**
     * Initializes the view hierarchy and sets up the SurfaceView
     * 
     * This method:
     * - Inflates the layout containing the SurfaceView
     * - Finds and configures the SurfaceView component
     * - Registers this class as a callback for surface events
     * 
     * The layout is inflated from R.layout.layout which should contain
     * a SurfaceView with the ID R.id.surfaceView.
     */
    private void initializeView() {
        // Inflate the layout containing the SurfaceView
        rootView = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.layout, null);
        
        // Find the SurfaceView in the inflated layout
        surfaceView = rootView.findViewById(R.id.surfaceView);
        
        // Register this class to receive surface lifecycle callbacks
        surfaceView.getHolder().addCallback(this);
    }

    /**
     * Returns the root view for this platform view
     * 
     * This method is called by Flutter to get the Android view that should
     * be displayed in the AndroidView widget. The returned view becomes part
     * of the Flutter widget tree.
     * 
     * @return The root LinearLayout containing the SurfaceView
     */
    @Nullable
    @Override
    public View getView() {
        return rootView;
    }

    /**
     * Called when the surface is created and ready for use
     * 
     * This is a crucial callback in the video playback lifecycle. When the surface
     * is created, we can safely attach the MediaPlayer to it for video rendering.
     * 
     * @param holder The SurfaceHolder whose surface has been created
     */
    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        // Connect the MediaPlayer to the surface for video rendering
        mediaPlayer.setDisplay(holder);
        
        // Log the surface creation for debugging
        Log.d(TAG, "Surface created - MediaPlayer attached to surface");
    }

    /**
     * Called when the surface dimensions or format change
     * 
     * This callback is useful for handling orientation changes, window resizing,
     * or other situations where the surface properties change during playback.
     * 
     * @param holder The SurfaceHolder whose surface has changed
     * @param format The new pixel format of the surface
     * @param width The new width of the surface
     * @param height The new height of the surface
     */
    @Override
    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {
        // Log surface changes for debugging and monitoring
        Log.d(TAG, String.format("Surface changed - Format: %d, Width: %d, Height: %d", 
                                format, width, height));
        
        // Note: MediaPlayer typically handles surface changes automatically,
        // but this callback can be used for custom handling if needed
    }

    /**
     * Called when the surface is destroyed
     * 
     * This callback is important for cleanup. When the surface is destroyed,
     * the MediaPlayer can no longer render video content, so we should handle
     * this situation gracefully.
     * 
     * @param holder The SurfaceHolder whose surface is being destroyed
     */
    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
        Log.d(TAG, "Surface destroyed - Video rendering stopped");
        
        // Note: The MediaPlayer will handle the surface destruction automatically,
        // but we could pause playback here if desired for better resource management
    }

    /**
     * Disposes of all resources used by this platform view
     * 
     * This method is called by Flutter when the AndroidView widget is removed
     * from the widget tree. It's crucial for preventing memory leaks and
     * properly releasing system resources.
     * 
     * The cleanup process:
     * 1. Stop video playback if currently playing
     * 2. Release the MediaPlayer and all associated resources
     */
    @Override
    public void dispose() {
        try {
            // Stop playback if the media player is currently playing
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                Log.d(TAG, "MediaPlayer stopped during disposal");
            }
        } catch (IllegalStateException e) {
            // Handle case where MediaPlayer is in an invalid state
            Log.w(TAG, "MediaPlayer was in invalid state during stop", e);
        } finally {
            // Always release the MediaPlayer resources
            mediaPlayer.release();
            Log.d(TAG, "MediaPlayer resources released");
        }
    }
}
