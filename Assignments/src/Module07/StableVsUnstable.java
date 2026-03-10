package Module07;

class Student {
    String name;
    int score;
    Student(String name, int score) { this.name = name; this.score = score; }
    public String toString() { return "(" + name + "," + score + ")"; }
}

public class StableVsUnstable {
    // Stable: Bubble Sort
    static void bubbleSort(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j].score > arr[j+1].score) {
                    Student t = arr[j]; arr[j] = arr[j+1]; arr[j+1] = t;
                }
    }

    // Unstable: Selection Sort
    static void selectionSort(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i+1; j < arr.length; j++)
                if (arr[j].score < arr[min].score) min = j;
            Student t = arr[min]; arr[min] = arr[i]; arr[i] = t;
        }
    }

    static void print(Student[] arr) {
        for (Student s : arr) System.out.print(s + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Student[] s1 = { new Student("A",90), new Student("B",80), new Student("C",90) };
        Student[] s2 = { new Student("A",90), new Student("B",80), new Student("C",90) };

        System.out.println("Original:");
        print(s1);

        bubbleSort(s1);
        System.out.println("Bubble Sort (Stable):");
        print(s1);

        selectionSort(s2);
        System.out.println("Selection Sort (Unstable):");
        print(s2);
    }
}