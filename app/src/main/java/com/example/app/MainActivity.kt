// Secure Door Access Control starter for Android. Runs the FaceOnLive engine on the device.
package com.example.app

import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.facesdk.facerecognitionsdk.kit.FaceDetectionParam
import com.facesdk.facerecognitionsdk.kit.FaceDetector
import com.facesdk.facerecognitionsdk.kit.FaceEngine

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "secure-door-access-control"
        private const val MATCH_THRESHOLD = 0.80f
        // Keep the license key out of source control (local.properties or a secrets store).
        private const val LICENSE_KEY = "YOUR_LICENSE_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FaceEngine.start(this, LICENSE_KEY) { code ->
            if (code != 0) Log.w(TAG, "Activation failed with code $code")
        }
    }

    /**
     * Compares a live photo with a reference photo. Runs on the engine worker, never the UI thread.
     * Calls back with (matched, similarity).
     */
    fun verify(probe: Bitmap, reference: Bitmap, onResult: (Boolean, Float) -> Unit) {
        FaceEngine.worker.execute {
            val probeFace = FaceDetector.detect(probe, FaceDetectionParam.allAttributes()).firstOrNull()
            val refFace = FaceDetector.detect(reference, FaceDetectionParam.allAttributes()).firstOrNull()
            val probeTemplate = probeFace?.let { FaceDetector.template(probe, it) }
            val refTemplate = refFace?.let { FaceDetector.template(reference, it) }
            if (probeTemplate == null || refTemplate == null) {
                onResult(false, 0f)
                return@execute
            }
            val score = FaceDetector.similarity(probeTemplate, refTemplate)
            onResult(score >= MATCH_THRESHOLD, score)
        }
    }
}
