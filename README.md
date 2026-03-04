# Digital Calendar: Date Tracker (JavaBasics_Task_204_V0.1)

## 📖 Description
This project marks the beginning of a digital calendar module. Its primary function is to retrieve the current date from the local system and display it to the user. This is achieved using the `LocalDate` class from the modern `java.time` package, which provides a clean and thread-safe way to handle date information.

## 📋 Requirements Compliance
- **Class Import**: `java.time.LocalDate`.
- **Variable Declaration**: Defines a variable named `currentCalendarDate`.
- **Method Usage**: Uses `LocalDate.now()` to fetch the current system date.
- **Console Output**: Prints the date in the standard ISO-8601 format (YYYY-MM-DD).
- **Goal**: Master basic date retrieval in Java.

## 🚀 Architectural Stack
- Java 8+ (Modern Date and Time API)

## 🏗️ Implementation Details
The application uses the `LocalDate` class, which is immutable and represents a date without a time-zone in the ISO-8601 calendar system. By calling the static method `.now()`, the program queries the system clock for the current date.

## 📋 Expected result
```text
Today's Date: 2026-03-04
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.LocalDate;

public class Solution {

    public static void main(String[] args) {
        LocalDate currentCalendarDate = LocalDate.now();
        System.out.println("Today's Date: " + currentCalendarDate);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
