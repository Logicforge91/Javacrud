public class Main {
 static void myMethod(String fname) {
  System.out.println(fname + " Refsnes");
    // System.out.println("I just got executed!");
  }

  static void checkAge(int age) {

    // If age is less than 18, print "access denied"
    if (age < 18) {
      System.out.println("Access denied - You are not old enough!");

    // If age is greater than, or equal to, 18, print "access granted"
    } else {
      System.out.println("Access granted - You are old enough!");
    }

  }

    static int myMethod(int x) {
    return 5 + x;
  }

  static int plusMethodInt(int x, int y) {
  return x + y;
}

static double plusMethodDouble(double x, double y) {
  return x + y;
}
 public static void printNumbers(int n) {
        if (n == 0) {
            return; // base case
        }
        printNumbers(n - 1); // recursive call
        System.out.println(n); // printing after recursion
    }

      public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // base case
        }
        return n * factorial(n - 1); // recursive call
    }



  public static void main(String[] args) {

    //  printNumbers(5);
          System.out.println(factorial(5)); // Output: 120


    // myMethod();
    //   myMethod("Liam");
    // myMethod("Jenny");
    // myMethod("Anja");
    // checkAge(20);
    // System.out.println(myMethod(3));

  //     int myNum1 = plusMethodInt(8, 5);
  // double myNum2 = plusMethodDouble(4.3, 6.26);
  // System.out.println("int: " + myNum1);
  // System.out.println("double: " + myNum2);

     // Primitive Data Types
        // byte myByte = 100;
        // short myShort = 30000;
        // int myInt = 100000;
        // long myLong = 15000000000L;
        // float myFloat = 5.75f;
        // double myDouble = 19.99d;
        // boolean isJavaFun = true;
        // char myGrade = 'A';

        // // Non-Primitive Data Type
        // String greeting = "Hello, Java World!";
        //  // Constant
        // final int MINUTES_PER_HOUR = 60;

        // // Printing all variables
        // System.out.println("Byte Value: " + myByte);
        // System.out.println("Short Value: " + myShort);
        // System.out.println("Int Value: " + myInt);
        // System.out.println("Long Value: " + myLong);
        // System.out.println("Float Value: " + myFloat);
        // System.out.println("Double Value: " + myDouble);
        // System.out.println("Boolean Value: " + isJavaFun);
        // System.out.println("Char Value: " + myGrade);
        // System.out.println("String Value: " + greeting);
        // System.out.println("Minutes Per Hour (Constant): " + MINUTES_PER_HOUR);

        //  // Type Casting Example
        // int intNumber = 9;
        // double doubleNumber = intNumber;  // Widening Casting
        // System.out.println("Widening Casting: int " + intNumber + " → double " + doubleNumber);

        // double myDoubleNumber = 9.78d;
        // int myIntNumber = (int) myDoubleNumber; // Narrowing Casting
        // System.out.println("Narrowing Casting: double " + myDoubleNumber + " → int " + myIntNumber);

        // // Using var (Java 10+)
        // var name = "Alice";
        // var age = 25;
        // System.out.println("Name (var): " + name);
        // System.out.println("Age (var): " + age);


//         int x = 10;
// int y = 3;

// System.out.println(x + y); // 13
// System.out.println(x - y); // 7
// System.out.println(x * y); // 30
// System.out.println(x / y); // 3
// System.out.println(x % y); // 1

// int z = 5;
// ++z;
// System.out.println(z); // 6
// --z;
// System.out.println(z); // 5

// boolean isRaining = false;

// if (isRaining) {
//   System.out.println("Bring an umbrella!");
// } else {
//   System.out.println("No rain today, no need for an umbrella!");
// }

// int time = 20;
// String result = (time < 18) ? "Good day." : "Good evening.";
// System.out.println(result);




    
    }
}
