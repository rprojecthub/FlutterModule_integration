import 'package:flutter/material.dart';
import 'package:test_integration/FirstScreen.dart';

void main() => runApp(const MyApp());

// entry point
@pragma('vm:entry-point')
void secondEntryPoint() {
  runApp(const MyApp());
}

//default entry point
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  // This widget is the root of your application.
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
        title: 'Flutter Module',
        home: const FirstScreen(),
    );
  }
}

//To test purpose - simple second screen app - android controlled entry point
/*class SecondApp extends StatelessWidget {
  const SecondApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      home: Scaffold(
        body: Center(
          child: Text("Second Entry Point Running"),
        ),
      ),
    );
  }
}*/