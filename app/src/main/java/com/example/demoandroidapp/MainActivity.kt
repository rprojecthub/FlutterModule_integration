package com.example.demoandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.dart.DartExecutor
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.FlutterInjector

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val flutterEngine = FlutterEngine(this)

        val appBundlePath = FlutterInjector.instance()
            .flutterLoader()
            .findAppBundlePath()

        val entrypoint = DartExecutor.DartEntrypoint(
            appBundlePath,
            "secondEntryPoint"
        )

        flutterEngine.dartExecutor.executeDartEntrypoint(entrypoint)

        FlutterEngineCache
            .getInstance()
            .put("my_engine", flutterEngine)

        startActivity(
            FlutterActivity
                .withCachedEngine("my_engine")
                .build(this)
        )

        finish()
    }
}
