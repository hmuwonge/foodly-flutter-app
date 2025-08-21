
import 'package:flutter/material.dart';
import 'package:foody/constants/constants.dart';

class MainScreen extends StatelessWidget{
  const MainScreen({super.key});

  // const MainScreen({super.key})

 @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Stack(
        children: [
          // Background image
         Container(
           height: height,
           width: width,
           color: kWhite,
         ),
          Align(
            alignment: Alignment.bottomCenter,
              child: Theme(data: Theme.of(context).copyWith(canvasColor: kPrimary),
                  child: BottomNavigationBar(
                      items:
                  const [
                    BottomNavigationBarItem(icon: Icon(Icons.home),label: 'Home'),
                    BottomNavigationBarItem(icon: Icon(Icons.search),label: 'Search'),
                    BottomNavigationBarItem(icon: Icon(Icons.shopping_cart),label: 'Cart'),
                    BottomNavigationBarItem(icon: Icon(Icons.person),label: 'Profile'),
                  ]
                  )
              ),
          )
        ],
      ),
    );
  }
}