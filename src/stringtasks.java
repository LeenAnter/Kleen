import java.util.Scanner;

public class stringtasks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StartMenu(sc);
    }

    // меню для всех 10 заданий
    public static void StartMenu(Scanner sc) {
        while (true) {
            System.out.println("1-10. Choose task (0 to exit): ");
            int choice = check(sc, 0, 10);
            sc.nextLine(); // съедаем перенос строки после nextInt()
            System.out.println();

            if (choice == 1) {
                task1();
            } else if (choice == 2) {
                task2();
            } else if (choice == 3) {
                task3();
            } else if (choice == 4) {
                task4();
            } else if (choice == 5) {
                task5(sc);
            } else if (choice == 6) {
                task6(sc);
            } else if (choice == 7) {
                task7(sc);
            } else if (choice == 8) {
                task8(sc);
            } else if (choice == 9) {
                task9(sc);
            } else if (choice == 10) {
                task10(sc);
            } else {
                System.out.println("Bye!");
                break;
            }
            System.out.println();
        }
    } // StartMenu

    public static int check(Scanner sc, int lim1, int lim2) {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input");
                System.out.print("Please enter an integer: ");
                sc.next();
            } else {
                int num = sc.nextInt();
                if (num >= lim1 && num <= lim2) {
                    return num;
                }
                System.out.println("Invalid Input");
                System.out.print("Please enter only from " + lim1 + " to " + lim2 + " integer: ");
            }
        }
    } // check

    public static void task1() {
        StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append(" ");
        sb.append("is");
        sb.append(" ");
        sb.append("fun");
        System.out.println(sb.toString());
    } // task1

    public static void task2() {
        StringBuilder sb = new StringBuilder("I love programming");
        sb.insert(7, "Java "); // индекс 7 это буква p
        System.out.println(sb.toString());
    } // task2

    public static void task3() {
        StringBuilder sb = new StringBuilder("Hello beautiful world");
        sb.delete(6, 16); // удаляем "beautiful " вместе с пробелом
        System.out.println(sb.toString());
    } // task3

    public static void task4() {
        StringBuilder sb = new StringBuilder("I like Pythin");
        sb.setCharAt(11, 'o');
        System.out.println(sb.toString());
    } // task4

    public static void task5(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.next();
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + sb.toString());
    } // task5

    public static void task6(Scanner sc) {
        System.out.print("Enter n: ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid Input");
            System.out.print("Please enter an integer: ");
            sc.next();
        }
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Invalid number.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(i);
            if (i < n) { // чтобы после последнего числа не было запятой
                sb.append(", ");
            }
        }
        System.out.println("Result: " + sb.toString());
    } // task6

    public static void task7(Scanner sc) {
        System.out.print("Enter sentence: ");
        String text = sc.nextLine();
        StringBuilder sb = new StringBuilder(text);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ' ') {
                sb.deleteCharAt(i);
                i--; // индексы сдвинулись, откатываем шаг
            }
        }
        System.out.println("Result: " + sb.toString());
    } // task7

    public static void task8(Scanner sc) {
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        StringBuilder sb = new StringBuilder(text);

        for (int i = 0; i < sb.length(); i++) {
            char ch = sb.charAt(i);
            if (ch >= '0' && ch <= '9') {
                sb.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + sb.toString());
    } // task8

    public static void task9(Scanner sc) {
        StringBuilder sb = new StringBuilder("Hello");

        while (true) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int cmd = check(sc, 1, 6);
            sc.nextLine();

            if (cmd == 1) {
                System.out.print("Text to append: ");
                String add = sc.nextLine();
                sb.append(add);
            } else if (cmd == 2) {
                System.out.print("Position (0-" + sb.length() + "): ");
                int pos = check(sc, 0, sb.length());
                sc.nextLine();
                System.out.print("Text to insert: ");
                String ins = sc.nextLine();
                sb.insert(pos, ins);
            } else if (cmd == 3) {
                if (sb.length() == 0) {
                    System.out.println("Text is empty");
                } else {
                    System.out.print("Index to delete (0-" + (sb.length() - 1) + "): ");
                    int idx = check(sc, 0, sb.length() - 1);
                    sc.nextLine();
                    sb.deleteCharAt(idx);
                }
            } else if (cmd == 4) {
                sb.reverse();
            } else if (cmd == 5) {
                System.out.println("Current text: " + sb.toString());
            } else {
                break;
            }
            System.out.println();
        }
    } // task9

    public static void task10(Scanner sc) {
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Student " + (i + 1) + " name: ");
            names[i] = sc.nextLine();
            System.out.print("Age: ");
            ages[i] = check(sc, 1, 120);
            System.out.print("Grade (0-100): ");
            grades[i] = check(sc, 0, 100);
            sc.nextLine();
            sum += grades[i];
            System.out.println();
        }

        double avg = (double) sum / 3; // чтобы не было целочисленного деления

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");
        for (int i = 0; i < 3; i++) {
            report.append(i + 1).append(". ").append(names[i])
                    .append(" | Age: ").append(ages[i])
                    .append(" | Grade: ").append(grades[i]).append("\n");
        }
        report.append("\nAverage grade: ").append(String.format("%.2f", avg));

        String finalReport = report.toString();
        System.out.println(finalReport);
    } // task10
}
