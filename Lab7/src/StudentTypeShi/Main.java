package StudentTypeShi;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // TODO 1: Create five Student objects.
        /* Create the following students:
            Student ID	Name	Grade
            24444001	Ali	    0
            24444002	Ayse	0
            24444003    Mehmet	0
            24444004    Zeynep	0
            24444005    Can	    0*/

        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);


        // TODO 2: Insert all students into studentList.

        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);


        // TODO 3: Enqueue all students into waitingQueue.

        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);


        // TODO 4: Display the initial waiting queue.

        waitingQueue.display();


        // TODO 5: Grade the first three students.
        // For each student:
        // a) Dequeue the student.
        // b) Assign the new grade.
        // c) Update the student's grade in studentList.
        // New grades: Ali = 80, Ayse = 95, Mehmet = 65.

        Student gradedStudent;

        gradedStudent = waitingQueue.dequeue();
        gradedStudent.setGrade(80);
        studentList.updateGrade(gradedStudent.getStudentId(), 80);

        gradedStudent = waitingQueue.dequeue();
        gradedStudent.setGrade(95);
        studentList.updateGrade(gradedStudent.getStudentId(), 95);

        gradedStudent = waitingQueue.dequeue();
        gradedStudent.setGrade(65);
        studentList.updateGrade(gradedStudent.getStudentId(), 65);


        // TODO 6: Display the remaining waiting queue.

        waitingQueue.display();


        // TODO 7: Search for student ID 24444004.
        // Display the student's information.

        Student foundStudent = studentList.search(24444004);

        if (foundStudent != null) {
            System.out.println("\nFound Student:");
            System.out.println(foundStudent);
        } else {
            System.out.println("Student not found.");
        }


        // TODO 8: Delete student ID 24444005.

        boolean deleted = studentList.delete(24444005);

        if (deleted) {
            System.out.println("\nStudent deleted successfully.");
        } else {
            System.out.println("\nStudent not found.");
        }


        // TODO 9: Display all student records.

        studentList.displayForward();

        // TODO 10: Choose one of the sorting algorithms and display the record.
        // Apply Selection Sort or Insertion Sort.

        studentList.selectionSort();

        System.out.println("\nStudent Records After Selection Sort:");
        studentList.displayForward();

    }
}

