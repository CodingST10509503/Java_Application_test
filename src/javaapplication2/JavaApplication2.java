package javaapplication2;


public class JavaApplication2 {
    /* This i how you make a multi line comment btw*/
    // These babies are for single line comments//
    
    
   //Strings are an array of characters if you wnated to know lmao
    //[J][o][h][n]
    //[x0001][x0002]...etc.
      //TO PRINT OUT NUMBER YOU DO NOT USE ""
    //int -  stores  integers hence the int wich are whole number with no decimal
    //They will always have an error unless typed correctly
    //float stored floating numbers such as 19.99 or any decimal number
    //char stores single letters such as 'D'
    //boolean - stores values with two states: true or false
    // The + symbol adds twon number together or adds two names together
    // final int means the value can never change
    /*byte	Stores whole numbers from -128 to 127
short	Stores whole numbers from -32,768 to 32,767
int	Stores whole numbers from -2,147,483,648 to 2,147,483,647
long	Stores whole numbers from -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
float	Stores fractional numbers. Sufficient for storing 6 to 7 decimal digits
double	Stores fractional numbers. Sufficient for storing 15 to 16 decimal digits
boolean	Stores true or false values
char	Stores a single character/letter or ASCII values*/
    //var is a keyword to immediatly detect the variable
    


    public static void main(String[] args) {
    System.out.println("My name is John");
    System.out.println("I am funny");
    System.out.println("Clown!");
    System.out.println("This has been fun");
    System.out.println(6590);
    int myNum = 15;
System.out.println(myNum);
myNum = 15;
System.out.println(myNum);
myNum = 20;  // myNum is now 20
System.out.println(myNum);
float myFloatNum = (5.99f);
System.out.println(myFloatNum);
char myLetter = 'D';
System.out.println(myLetter);
boolean myBool = true;
System.out.println(myBool);
String firstName = "John ";
String lastName = "Doe";
String fullName = firstName + lastName;
System.out.println(fullName);
int x = 5;
int y = 6;
System.out.println(x + y);
 x = 5; y = 6;
System.out.println("The sum is " + x + y);   // Prints: The print sum is 56
x = 5;
y = 6;
System.out.println(x + y);
final int MINUTES_PER_HOUR = 60;
System.out.println(MINUTES_PER_HOUR);
final int BIRTHYEAR = 1980;
System.out.println(BIRTHYEAR);


//here is an example with student data
//ID       |Age   |Name |Gender   |Grade   |Good student?
//414141   |13    |John |Male     | A      |  true
String studentName = "John";
int studentID = 414141;
int studentAge = 13;
String StudentGender = "Male";
char studentGrade = 'A';
boolean mybool = true;

// Print variables
System.out.println("Student name: " + studentName);
System.out.println("Student id: " + studentID);
System.out.println("Student age: " + studentAge);
System.out.println("Student gender" + StudentGender);
System.out.println("Student grade: " + studentGrade);
System.out.println("mybool" + mybool);
// Create integer variables
int length = 4;
int width = 6;
int area;

// Calculate the area of a rectangle
area = length * width;

// Print variables
System.out.println("Length is: " + length);
System.out.println("Width is: " + width);
System.out.println("Area of the rectangle is: " + area);

var o = 5;  // x is an int
System.out.println(o);/*
//This is an invoice */
  
    }
    
    //this is how not to code
    
    public static void mymethod (String[] args) {
        System.out.println("ha ha you are funny");
       
    }}
