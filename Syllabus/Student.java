package Syllabus;



public class Student {

    String name;
    int marksObtained;
    static String collegeName = "LPU";
    static final int MAX_MARKS = 100;

    public Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }

    public void printPercentage() {
        double percentage = ((double) marksObtained / MAX_MARKS) * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);
    }

    public static void main(String[] args) {

        Student s1 = new Student("Manas", 87);
        Student s2 = new Student("Nikhil", 92);

        System.out.println("Name: " + s1.name);
        System.out.println("College: " + Student.collegeName);
        System.out.println("Marks Obtained: " + s1.marksObtained);
        s1.printPercentage();

        System.out.println();

        System.out.println("Name: " + s2.name);
        System.out.println("College: " + Student.collegeName);
        System.out.println("Marks Obtained: " + s2.marksObtained);
        s2.printPercentage();
    }
}