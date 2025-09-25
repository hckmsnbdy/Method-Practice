package com.pluralsight;

import java.sql.SQLOutput;

public class Hello {
    /*EXERCISE 1
Create a Java application named MethodPractice.
Remember: When creating a new Java project, create a new git repository and
commit your changes often! Don’t forget to push to github.com. Always create
the Github repository before creating a new Java project.
1. Create a new package com.pluralsight and a new file named
Hello.java
2. Create these methods:
c. main()
d. sayHello() that prints "Hello, World!"
e. sayGoodbye() that prints "Goodbye!"
f. sayGoodMorning() that prints "Good morning!"
g. Call each method from main()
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
    public static void sayHello(){
        System.out.println("Hello,World");
    }
    public static void sayGoodbye(){
        System.out.println("Goodbye!");
    }
    public static void sayGoodMorning(){
        System.out.println("oodMorning!");
    }
    public static void main(String[] args) {
        sayHello();
        sayGoodbye();
        sayGoodMorning();
    }
}
