import 'package:flutter/material.dart';
import 'missed_medicine_page.dart';



void main(){
  runApp(
    
    MaterialApp(home: callhome(),)
  );
}

class callhome extends StatefulWidget{
  @override
  State<callhome> createState() => _callhomeState();
}

class _callhomeState extends State<callhome> {
   @override
  void initState() {
    super.initState();
    // Navigate after 2 seconds
    Future.delayed(Duration(milliseconds: 2000), () {
      Navigator.pushReplacement(
        context,
        MaterialPageRoute(builder: (context) => MissedMedicinePage()),
      );
    });
  }

  @override
  Widget build(BuildContext context) {
   return
   Scaffold(
    body: Padding(
        padding: const EdgeInsets.only(bottom: 13.0),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.spaceBetween,
          crossAxisAlignment: CrossAxisAlignment.center,
          children: [
            Container(),
            Center(child: Image.asset("assets/images/drago_dose_logo.png", width: 200)),
            Row(
              mainAxisAlignment: MainAxisAlignment.center,
              children: [
                Image.asset("assets/images/drago_dose_logo.png", width: 150),
                Text("DragoCare",style: TextStyle(color: Colors.teal,fontWeight: FontWeight.bold,fontSize: 24,fontStyle: FontStyle.italic),)
              ],
            ),
          ],
        ),
      ),
   );
  }
}