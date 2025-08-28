import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter_screenutil/flutter_screenutil.dart';
import 'package:foody/common/app_style.dart';
import 'package:foody/common/custom_appbar.dart';
import 'package:foody/common/custom_container.dart';
import 'package:foody/common/reusable_text.dart';
import 'package:foody/constants/constants.dart';
import 'package:foody/views/categories/catgeory_page.dart';
import 'package:foody/views/home/recommendations.dart';
import 'package:foody/views/home/widgets/category_list.dart';
import 'package:foody/views/home/widgets/foods_list.dart';
import 'package:foody/views/home/widgets/heading.dart';
import 'package:foody/views/home/widgets/nearby_restaurants.dart';
import 'package:get/get.dart';
import 'package:get/get_core/src/get_main.dart';
import 'package:get/get_navigation/src/routes/transitions_type.dart';

import 'all_fastest_foods.dart';
import 'all_nearby_restaurants.dart';

class HomePage extends StatelessWidget {
  const HomePage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: kPrimary,
      appBar: PreferredSize(
          preferredSize: Size.fromHeight(130.h), child: const CustomAppBar()),
      body: SafeArea(
        child: CustomContainer(
            containerContent: Column(
              children: [
                const CategoryList(),
                Heading(
                  text: "Nearby Restaurants",
                  onTap: () {
                    Get.to(() =>const AllNearbyRestaurants(),
                        transition: Transition.cupertino,
                        duration: const Duration(milliseconds: 900));
                  },
                ),

                const NearbyRestaurants(),

                Heading(
                  text: "Try Something New",
                  onTap: () {
                    Get.to(() => const RecommendationsPage(),
                        transition: Transition.cupertino,
                        duration: const Duration(milliseconds: 900));
                  },
                ),

                const FoodsList(),

                Heading(
                  text: "Food closer to you",
                  onTap: () {
                    Get.to(() => const AllFastestFoods(),
                        transition: Transition.cupertino,
                        duration: const Duration(milliseconds: 900));
                  },
                ),
                const FoodsList(),
              ],
            )),
      ),
    );
  }
}
