import java.util.Scanner;
import java.util.Random;

public class ExtraTasks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StartMenu(sc);
    }

    // Менюшка
    public static void StartMenu(Scanner sc) {
        while (true) {
            System.out.println("1. Battleship");
            System.out.println("2. Wheel of Fortune");
            System.out.println("3. Maze Explorer");
            System.out.println("0. Exit");
            System.out.print("Choose project: ");

            int choice = check(sc, 0, 3);
            System.out.println();

            if (choice == 1) {
                battleship(sc);
            } else if (choice == 2) {
                wheelOfFortune(sc);
            } else if (choice == 3) {
                mazeExplorer(sc);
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

    public static void water(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ('~');
            }
        }
    } // water

    public static void printBoard(char[][] desk, boolean hideShips) {
        for (int row = 0; row < desk.length; row++) {
            System.out.print("|");
            for (int col = 0; col < desk[row].length; col++) {
                if (hideShips && desk[row][col] == 'S') {
                    System.out.print("~"); // прячем корабли ПК
                } else {
                    System.out.print(desk[row][col]);
                }
                System.out.print("|");
            }
            System.out.println();
        }
    } // printBoard

    // Project 1: Battleship
    public static void battleship(Scanner sc) {
        Random rd = new Random();
        char[][] desk = new char[10][10];
        char[][] desk2 = new char[10][10];
        water(desk); // заполнил водой доску свою
        water(desk2); // заполнил водой доску ПК

        int boatsMax = 3;

        // ставим свои корабли
        for (int i = 1; i <= boatsMax; i++) {
            System.out.print("Please choose Row (0-9) for " + i + " boat: ");
            int chooseRow = check(sc, 0, 9);
            System.out.print("Please choose Column (0-9) for " + i + " boat: ");
            int chooseColumn = check(sc, 0, 9);

            if (desk[chooseRow][chooseColumn] == 'S') {
                System.out.println("There is already a boat");
                i--;
                System.out.println();
                continue; // возвращаюсь в начало цикла убрав попытку чтобы не засчитало
            } else {
                desk[chooseRow][chooseColumn] = 'S';
                System.out.println();
            }
        }

        // ПК ставит свои корабли рандомно
        int pcBoats = 0;
        while (pcBoats < boatsMax) {
            int r = rd.nextInt(10);
            int c = rd.nextInt(10);
            if (desk2[r][c] != 'S') {
                desk2[r][c] = 'S';
                pcBoats++;
            }
        }

        int myShips = boatsMax;
        int pcShips = boatsMax;
        int myShots = 0;
        int pcShots = 0;

        while (myShips > 0 && pcShips > 0) {
            System.out.println("Your desk: ");
            printBoard(desk, false);
            System.out.println("Computer desk: ");
            printBoard(desk2, true);
            System.out.println();

            // мой выстрел
            int shotRow;
            int shotCol;
            while (true) {
                System.out.print("Your shot row (0-9): ");
                shotRow = check(sc, 0, 9);
                System.out.print("Your shot column (0-9): ");
                shotCol = check(sc, 0, 9);

                if (desk2[shotRow][shotCol] == 'X' || desk2[shotRow][shotCol] == 'o') {
                    System.out.println("You already shot here, try again");
                } else {
                    myShots++;
                    break;
                }
            }

            if (desk2[shotRow][shotCol] == 'S') {
                desk2[shotRow][shotCol] = 'X';
                pcShips--;
                System.out.println("Hit!");
            } else {
                desk2[shotRow][shotCol] = 'o';
                System.out.println("Miss.");
            }

            if (pcShips == 0) {
                break;
            }

            // выстрел ПК
            int pcRow;
            int pcCol;
            while (true) {
                pcRow = rd.nextInt(10);
                pcCol = rd.nextInt(10);
                if (desk[pcRow][pcCol] != 'X' && desk[pcRow][pcCol] != 'o') {
                    pcShots++;
                    break;
                }
            }

            System.out.println("Computer shot: row " + pcRow + ", column " + pcCol);
            if (desk[pcRow][pcCol] == 'S') {
                desk[pcRow][pcCol] = 'X';
                myShips--;
                System.out.println("Hit!");
            } else {
                desk[pcRow][pcCol] = 'o';
                System.out.println("Miss.");
            }

            System.out.println("Ships left -> You: " + myShips + ", Computer: " + pcShips);
            System.out.println();
        }

        System.out.println("Your desk: ");
        printBoard(desk, false);
        System.out.println("Computer desk: ");
        printBoard(desk2, true);

        if (pcShips == 0) {
            System.out.println("You win! Valid shots: " + myShots);
        } else {
            System.out.println("Computer wins! Computer valid shots: " + pcShots);
        }
    } // battleship

    // Project 2: Wheel of Fortune
    public static void wheelOfFortune(Scanner sc) {
        Random rd = new Random();
        String[] words = {"JAVA", "MATRIX", "VECTOR", "POINTER", "COMPILER", "METHOD"};
        String word = words[rd.nextInt(words.length)];
        boolean[] open = new boolean[word.length()];
        String used = ""; // чтобы не повторять даже неправильные буквы

        int tries = 6;
        int score = 0;

        while (tries > 0 && !allOpen(open)) {
            System.out.print("Word: ");
            printWord(word, open);
            System.out.println();
            System.out.println("Score: " + score + " | Tries left: " + tries);
            System.out.print("Guess (A-Z): ");

            String input = sc.next();
            if (input.length() != 1) {
                System.out.println("Invalid input, enter one letter A-Z");
                System.out.println();
                continue;
            }

            char ch = input.charAt(0);
            if (ch < 'A' || ch > 'Z') {
                System.out.println("Invalid input, use uppercase A-Z");
                System.out.println();
                continue;
            }

            if (used.indexOf(ch) != -1) {
                System.out.println("You already tried this letter");
                System.out.println();
                continue;
            }

            used += ch;

            int count = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == ch) {
                    open[i] = true;
                    count++;
                }
            }

            if (count > 0) {
                score += count * 10;
                System.out.println("Correct! +" + (count * 10) + " points");
            } else {
                tries--;
                System.out.println("Wrong! Tries left: " + tries);
            }
            System.out.println();
        }

        System.out.println("Word was: " + word);
        System.out.println("Final score: " + score);
        if (allOpen(open)) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
    } // wheelOfFortune

    public static void printWord(String word, boolean[] open) {
        for (int i = 0; i < word.length(); i++) {
            if (open[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
    } // printWord

    public static boolean allOpen(boolean[] open) {
        for (int i = 0; i < open.length; i++) {
            if (!open[i]) {
                return false;
            }
        }
        return true;
    } // allOpen

    // Project 3: Maze Explorer
    public static void mazeExplorer(Scanner sc) {
        // 0 - path, 1 - wall, 2 - exit
        int[][] maze = {
                {1, 1, 1, 1, 1, 1},
                {1, 0, 0, 1, 0, 1},
                {1, 0, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 1},
                {1, 1, 1, 0, 2, 1},
                {1, 1, 1, 1, 1, 1}
        };

        int pRow = 1;
        int pCol = 1;
        int moves = 0;

        while (true) {
            printMaze(maze, pRow, pCol);
            System.out.println("Moves: " + moves);
            System.out.print("Move (up/down/left/right/exit): ");

            String cmd = sc.next().toLowerCase();
            if (cmd.equals("exit")) {
                System.out.println("You quit after " + moves + " moves");
                break;
            }

            int nextRow = pRow;
            int nextCol = pCol;

            if (cmd.equals("up")) {
                nextRow--;
            } else if (cmd.equals("down")) {
                nextRow++;
            } else if (cmd.equals("left")) {
                nextCol--;
            } else if (cmd.equals("right")) {
                nextCol++;
            } else {
                System.out.println("Invalid command");
                System.out.println();
                continue;
            }

            if (nextRow < 0 || nextRow >= maze.length || nextCol < 0 || nextCol >= maze[nextRow].length) {
                System.out.println("You can't go outside the maze");
                System.out.println();
                continue;
            }

            if (maze[nextRow][nextCol] == 1) {
                System.out.println("There is a wall");
                System.out.println();
                continue;
            }

            pRow = nextRow;
            pCol = nextCol;
            moves++;

            if (maze[pRow][pCol] == 2) {
                printMaze(maze, pRow, pCol);
                System.out.println("You reached the exit in " + moves + " moves!");
                break;
            }
            System.out.println();
        }
    } // mazeExplorer

    public static void printMaze(int[][] maze, int pRow, int pCol) {
        System.out.println("Legend: # wall, . path, E exit, P player");
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if (row == pRow && col == pCol) {
                    System.out.print("P ");
                } else if (maze[row][col] == 1) {
                    System.out.print("# ");
                } else if (maze[row][col] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    } // printMaze
}