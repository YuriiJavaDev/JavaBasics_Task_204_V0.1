package com.yurii.pavlenko;

import java.time.LocalDate;

/**
 * Digital calendar date initialization.
 * Description: Captures the current local date and displays it to the user.
 */
public class Solution {

    public static void main(String[] args) {
        // Capture the current system date
        LocalDate currentCalendarDate = LocalDate.now();

        // Display the date on the screen
        System.out.println("Today's Date: " + currentCalendarDate);
    }
}