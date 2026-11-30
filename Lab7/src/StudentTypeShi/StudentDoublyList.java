package StudentTypeShi;


public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // TODO 1: Insert a student at the end.
    // Step 1: Create a new node.
    // Step 2: If the list is empty, update head and tail.
    // Step 3: Otherwise, connect the new node to the current tail.
    // Step 4: Update tail.
    public void insertEnd(Student student) {

        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // TODO 2: Search for a student using studentId.
    // Step 1: Start from head.
    // Step 2: Traverse the list.
    // Step 3: Compare each student's ID with the given ID.
    // Step 4: Return the student if found; otherwise return null.
    public Student search(int studentId) {

        Node current = head;

        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // TODO 3: Update a student's grade.
    // Step 1: Search for the student while calling the search method.
    // Step 2: If found, update the grade and return true.
    // Step 3: Otherwise, return false.
    public boolean updateGrade(int studentId, int newGrade) {

        Student student = search(studentId);

        if (student != null) {
            student.setGrade(newGrade);
            return true;
        }

        return false;
    }

    // TODO 4: Delete a student using studentId.
    // Step 1: Search for the node.
    // Step 2: If the node is the head, update head.
    // Step 3: Otherwise, connect its previous node to its next node.
    // Step 4: If the node is the tail, update tail.
    // Step 5: Otherwise, update the next node's prev reference.
    // Step 6: Return true if deleted, false otherwise.
    public boolean delete(int studentId) {

        Node current = head;

        while (current != null && current.data.getStudentId() != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    // TODO 5: Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // TODO 7: Implement Selection Sort (iterative).
    // Step 1: Start from the head.
    // Step 2: Assume the current node contains the minimum grade.
    // Step 3: Traverse the remaining nodes to find the minimum grade.
    // Step 4: Swap the Student references in the two nodes.
    // Step 5: Move to the next node and repeat.
    public void selectionSort() {

        Node current = head;

        while (current != null) {

            Node minNode = current;
            Node searchNode = current.next;

            while (searchNode != null) {

                if (searchNode.data.getGrade() < minNode.data.getGrade()) {
                    minNode = searchNode;
                }

                searchNode = searchNode.next;
            }

            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            current = current.next;
        }
    }

    // TODO 8: Implement Insertion Sort (iterative).
    // Step 1: Start from the second node.
    // Step 2: Store the current student's information.
    // Step 3: Compare the current grade with previous grades.
    // Step 4: Swap the datas of each students
    // Step 5: Continue until the end of the list.
    public void insertionSort() {

        Node current = head;

        if (current == null) {
            return;
        }

        current = current.next;

        while (current != null) {

            Student temp = current.data;
            Node previous = current.prev;

            while (previous != null &&
                    previous.data.getGrade() > temp.getGrade()) {

                previous.next.data = previous.data;
                previous = previous.prev;
            }

            if (previous == null) {
                head.data = temp;
            } else {
                previous.next.data = temp;
            }

            current = current.next;
        }
    }
}

