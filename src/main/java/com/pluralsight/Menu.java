package com.pluralsight;
/*
3. Create a new file named Menu.java
h. Create main() method
i. Create a method called displayMenu() that prints:
        "=== MENU ==="
        "1. Coffee - $3.99"
        "2. Tea - $2.99"
        "3. Cookie - $1.99"
j. Call it twice from main() to see it's reusable
        111
        4. Create a new file named Format.java
k. Create a main() method
a. Create this method: formatName(String first,
                                  String last)
b. It should RETURN "Last, First" format
l. Example: formatName("Bob", "Smith") returns "Smith, Bob"
m. Call it in your main and put it in the () of a System.out.println().
Bonus: set the return of the method call in a variable and print that!
        5. Create a new file named CompareNumbers.java
n. Create a main() method
o. Create this method: isEven(int number)
a. returns true if even
p. Create: isPositive(double number)
q. returns true if > 0
r. Call these within a sout to view if your methods work or not. EX.
        System.out.println(isEven(5)); should display false

        **/
public class Menu {
    public static void displayMenu(){
        System.out.println("=== MENU ===");
        System.out.println("1. Coffee - $3.99");
        System.out.println("2. Tea - $2.99");
        System.out.println("3. Cookie - $1.99");
    }

    public static void main(String[] args) {
        displayMenu();
        displayMenu();
    }
}
