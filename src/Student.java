public class Student {
    private String name;
    private String major;
    private int creditsCompleted;

    // The class is the blueprint. It defines what every Student object has.
    public Student(String name, String major, int creditsCompleted) {
        this.name = name;
        this.major = major;
        this.creditsCompleted = creditsCompleted;
    }

    // This method shows behavior that every Student object can perform.
    public void displayStudentInfo() {
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("Credits completed: " + creditsCompleted);
    }

    // This method changes the data inside one specific Student object.
    public void addCredits(int credits) {
        creditsCompleted += credits;
    }
}