public class Main {
    public static void main(String[] args) {
        System.out.println("Difference Between Classes and Objects");
        System.out.println();

        // Student is the class. It is the blueprint used to create objects.
        Student studentOne = new Student("Maria", "Computer Science", 45);

        // studentTwo is a separate object created from the same Student class.
        Student studentTwo = new Student("James", "Cybersecurity", 60);

        System.out.println("Student Object 1:");
        studentOne.displayStudentInfo();

        System.out.println();

        System.out.println("Student Object 2:");
        studentTwo.displayStudentInfo();

        System.out.println();

        // This changes only studentOne. It does not change studentTwo.
        studentOne.addCredits(3);

        System.out.println("After adding 3 credits to Student Object 1:");
        studentOne.displayStudentInfo();

        System.out.println();

        System.out.println("Student Object 2 stays separate:");
        studentTwo.displayStudentInfo();
    }
}