import java.util.Scanner;



// User Class

class User {
    // Private fields (encapsulation)
    private String name;
    private int age;
    private String hobby;

    // constructor to init name and age
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method 1: display name + age
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Method 2 (Overloaded): display name + age + hobby
    public void displayInfo(String hobby) {
        this.hobby = hobby;
        System.out.println("Name: " + name + ", Age: " + age + ", Hobby: " + hobby);
    }

    // Method 3 (Overloaded): display name + years until retirement
    public void displayInfo(int yearsToRetirement) {
        System.out.println(name + " will retire in " + yearsToRetirement + " years.");
    }

    // get age so we can calculate retirement
    public int getAge() {
        return age;
    }
}



// Main Class

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // name input
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // age input
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine(); // consume newline

        // create new User object
        User user = new User(name, age);

        // display basic info
        user.displayInfo();

        // hobby input
        System.out.print("Enter your hobby: ");
        String hobby = input.nextLine();

        // display all the things but with hobby this time
        user.displayInfo(hobby);

        // retirement calculator
        int retirementAge = 65;
        int yearsLeft = retirementAge - user.getAge();
        if (yearsLeft < 0) {
            yearsLeft = 0; // Already retired
        }

        // Display info with years to retirement
        user.displayInfo(yearsLeft);

        input.close();
    }
}
