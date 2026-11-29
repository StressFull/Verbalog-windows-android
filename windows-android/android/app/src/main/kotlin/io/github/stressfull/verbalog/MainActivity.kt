package io.github.stressfull.verbalog

import android.view.WindowManager
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        // While a meeting is transcribed the screen stays on (Android would stop the
        // app otherwise), so dim it as far as it goes to save the battery.
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "verbalog/screen").setMethodCallHandler { call, result ->
            val attrs = window.attributes
            when (call.method) {
                "dim" -> attrs.screenBrightness = 0.01f
                "restore" -> attrs.screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE
                else -> {
                    result.notImplemented()
                    return@setMethodCallHandler
                }
            }
            window.attributes = attrs
            result.success(null)
        }
    }
}
