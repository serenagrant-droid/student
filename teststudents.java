import java.util.ArrayList;

public class TestStudents {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(10, "Serena", "SC"));
        students.add(new Student(3, "Michael", "GA"));
        students.add(new Student(7, "Alicia", "NC"));
        students.add(new Student(1, "David", "FL"));
        students.add(new Student(5, "Brianna", "TX"));
        students.add(new Student(8, "Zach", "NY"));
        students.add(new Student(2, "Olivia", "CA"));
        students.add(new Student(9, "Henry", "VA"));
        students.add(new Student(4, "Chloe", "SC"));
        students.add(new Student(6, "Ethan", "AL"));

        System.out.println("Original List:");
        students.forEach(System.out::println);

        SelectionSort.selectionSort(students, new SortByName());
        System.out.println("\nSorted by Name:");
        students.forEach(System.out::println);

        SelectionSort.selectionSort(students, new SortByRollno());
        System.out.println("\nSorted by Roll Number:");
        students.forEach(System.out::println);
    }
}
