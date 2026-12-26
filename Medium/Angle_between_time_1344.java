public class Angle_between_time_1344 {
    public static double angleClock(int hour, int minutes) {
        double min_to_hand = minutes / 5.0; // Convert minutes to the equivalent hour position on the clock (0-11)
        
        hour=hour%12; // Convert hour to 12-hour format if it's greater than 12 and also handle the case when hour is 12 (which should be treated as 0)

        double diff = 0;
        if (hour >=min_to_hand) {
            diff = (Math.abs((hour - min_to_hand)) * 30) + minutes / 2.0;
        } else {

            diff = (Math.abs((hour - min_to_hand)) * 30) - minutes / 2.0;
        }

        diff=Math.abs(diff);
        return (diff>360-diff)?360-diff:diff; // Return the smaller angle between the two hands
    }

    public static void main(String[] args) {
        // Test case 1
        int hour1 = 3;
        int minutes1 = 15;
        System.out.println(angleClock(hour1, minutes1)); // Output: 7.5

        // Test case 2
        int hour2 = 12;
        int minutes2 = 30;
        System.out.println(angleClock(hour2, minutes2)); // Output: 165.0

        // Test case 3
        int hour3 = 9;
        int minutes3 = 0;
        System.out.println(angleClock(hour3, minutes3)); // Output: 90.0

        // Test case 4
        int hour4 = 6;
        int minutes4 = 0;
        System.out.println(angleClock(hour4, minutes4)); // Output: 180.0
    }
}


//Solved date:26/12/2026
//This code calculates the angle between the hour and minute hands of a clock given the hour and minutes as input. 
// It converts the hour to a 12-hour format, calculates the positions of both hands, and then computes the absolute difference between them to find the smaller angle.

//Problem link:https://leetcode.com/problems/angle-between-hands-of-a-clock/?envType=study-plan-v2&envId=leetcode-75