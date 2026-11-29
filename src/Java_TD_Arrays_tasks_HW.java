import java.util.Scanner;

public class Java_TD_Arrays_tasks_HW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Task 11");
        int[] arr_tak_1 = new int[]{2, 4, 6, 8, 1, 3, 5, 7};
        int sum_tal_1 = 0;
        for (int row = 0; row < arr_tak_1.length; row++) {
            if (row % 2 != 0) { // берем только нечетные индексы: 1, 3, 5, 7
                sum_tal_1 += arr_tak_1[row];
            }
        }
        System.out.println("Sum: " + sum_tal_1);
        System.out.println();

        System.out.println("Task 12");
        int[] arr_tak_2 = new int[10];
        int kratny_three_task2 = 0;
        for (int row = 0; row < arr_tak_2.length; row++) { // перебираю числа
            System.out.println();
            System.out.print("Enter the number which I add in row: ");
            int chose = sc.nextInt();
            arr_tak_2[row] = chose;
            System.out.print("Row now: ");
            for (int row2 = 0; row2 < arr_tak_2.length; row2++) {
                System.out.print(arr_tak_2[row2] + " ");
            }
            System.out.println(); // просто показываю пользователю как меняется список
            if (arr_tak_2[row] % 3 == 0) {
                kratny_three_task2++;
            }
        } // закончил перебор чисел
        System.out.println("Kratny three: " + kratny_three_task2);
        System.out.println();

        System.out.println("Task 13");
        int[] arr_tak_3 = new int[]{5, 2, 8, 2, 7};
        boolean find_task13 = false;
        System.out.print("Search: ");
        int search_T13 = sc.nextInt();
        int index_T13 = 0;
        for (int row = 0; row < arr_tak_3.length; row++) {
            if (search_T13 == arr_tak_3[row]) {
                find_task13 = true;
                index_T13 = row;
                break;
            }
        }
        if (find_task13) {
            System.out.println("Index: " + index_T13);
        } else {
            System.out.println("Not found");
        }
        System.out.println();

        System.out.println("Task 14");
        int[] arr_task14 = new int[]{4, 12, 7, 20, 3, 15, 1};
        System.out.print("Enter limit: ");
        int limit_task14 = sc.nextInt();
        for (int row = 0; row < arr_task14.length; row++) {
            if (arr_task14[row] > limit_task14) {
                arr_task14[row] = limit_task14;
            }
        }
        for (int row = 0; row < arr_task14.length; row++) {
            System.out.print(arr_task14[row] + " ");
        }
        System.out.println();
        System.out.println();

        System.out.println("Task 15");
        int[] prices_task15 = new int[]{10, 20, 15, 5, 25};
        int total_task15 = 0;
        for (int row = 0; row < prices_task15.length; row++) {
            total_task15 += prices_task15[row];
        }
        double avg_task15 = (double) total_task15 / prices_task15.length;
        System.out.println("Total: " + total_task15 + "; average: " + avg_task15);
        System.out.println();

        System.out.println("Task 16");
        int[] scores_task16 = new int[6];
        int passed_task16 = 0;
        for (int row = 0; row < scores_task16.length; row++) {
            System.out.print("Enter score (0-100): ");
            scores_task16[row] = sc.nextInt();
            if (scores_task16[row] >= 60) {
                passed_task16++;
            }
        }
        System.out.println("Passed: " + passed_task16);
        System.out.println();

        System.out.println("Task 17");
        int[] arr_task17 = new int[]{1, 3, 5, 2, 4, 6};
        int[] doubled_task17 = new int[arr_task17.length];
        for (int row = 0; row < arr_task17.length; row++) {
            doubled_task17[row] = arr_task17[row] * 2;
        }
        for (int row = 0; row < arr_task17.length; row++) {
            System.out.print(arr_task17[row] + " ");
        }
        System.out.println();
        for (int row = 0; row < doubled_task17.length; row++) {
            System.out.print(doubled_task17[row] + " ");
        }
        System.out.println();
        System.out.println();

        System.out.println("Task 18");
        int[] first_task18 = new int[]{1, 2, 3, 4, 5, 6};
        int[] second_task18 = new int[]{1, 8, 3, 9, 5, 0};
        int matches_task18 = 0;
        for (int row = 0; row < first_task18.length; row++) {
            if (first_task18[row] == second_task18[row]) {
                matches_task18++;
            }
        }
        System.out.println("Matches: " + matches_task18);
        System.out.println();

        System.out.println("Task 19");
        int[][] matrix_task19 = new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int row = 0; row < matrix_task19.length; row++) {
            int row_sum = 0;
            for (int col = 0; col < matrix_task19[row].length; col++) {
                row_sum += matrix_task19[row][col];
            }
            System.out.print(row_sum);
            if (row < matrix_task19.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();

        System.out.println("Task 20");
        int[][] matrix_task20 = new int[][]{
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };
        for (int row = 0; row < matrix_task20.length; row++) {
            int max_in_row = matrix_task20[row][0];
            for (int col = 1; col < matrix_task20[row].length; col++) {
                if (matrix_task20[row][col] > max_in_row) {
                    max_in_row = matrix_task20[row][col];
                }
            }
            System.out.print(max_in_row);
            if (row < matrix_task20.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
