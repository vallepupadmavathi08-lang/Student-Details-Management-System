
class Student {
    String name;
    int rollNumber;
    int[] marks = new int[5];

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("Marks in 5 Subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
    }

    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 88, 95};

        Student s1 = new Student("Rahul", 101, marks);

        s1.display();
    }
}
