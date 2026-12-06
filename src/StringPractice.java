import java.util.Locale;

public class StringPractice {
    public static void seven() {
        String vowels = "aeiou";
        String word = "Education";
        int vowelCount = 0;
        String word2 = word.toLowerCase(Locale.ROOT);
        for (int i = 0; i < word2.length(); i++) {
            for (int j = 0; j < vowels.length(); j++) {
                if (word2.charAt(i) == vowels.charAt(j)) {
                    vowelCount++;
                }
            }
        }
        System.out.println(word + " -> "+ vowelCount);
    }

    public static void eight() {
        String word = "Java2026!";
        String nums = "0123456789";
        int numCount = 0;
        for (int i = 0; i < word.length(); i++) {
            for (int j = 0; j < nums.length(); j++) {
                if (word.charAt(i) == nums.charAt(j)){
                    numCount++;
                }
            }
        }
        System.out.println(word + " -> " + numCount);
    }
    public static String nine(String nineword) { // сделал функцией с возвратом чтобы потом юзать
        String reversed = "";
        for (int i = nineword.length() - 1; i >= 0; i--) {
            reversed += nineword.charAt(i);
        }
        return reversed;
    }

    public static void ten() {
        String word = "Programming";
        String word2 = "Level";
        String word3 = "Was it a car or a cat I saw";
        String word4 = "2002";
        tenhelper(word);
        tenhelper(word2);
        tenhelper(word3);
        tenhelper(word4);
    }

    public static void tenhelper(String Ten_word) {
        boolean Polidrom = false;
        String cleaned = "";
        for (int i = 0; i < Ten_word.length(); i++) {
            if(Ten_word.charAt(i) != ' '){
                cleaned += Ten_word.charAt(i);
            }
        }
        String rev_clean = nine(cleaned);
        if(cleaned.equalsIgnoreCase(rev_clean)){
            Polidrom = true;
        }
        System.out.println(Ten_word + " -> " + nine(Ten_word));
        if (Polidrom) {
            System.out.println("Polidrom");
        } else  {
            System.out.println("Not Polidrom");
        }
        System.out.println();
    }

    public static void eleven() {
        String word = "Was it a car or a cat I saw? — Я видел машину или кота?           fdf         ";
        int countWords = 0;
        String word2 = word.trim(); // чтобы не видоизменять текст
        if (word2.length() > 0) {
            countWords = 1; // считаем и первое слово без пробела
            for (int i = 0; i < word2.length(); i++) {
                if (i != word2.length() - 1) { // проверяем на длину, дабы не вызвать ошибку(вызвав i + 1)
                    if (word2.charAt(i) == ' ') {//если это пробел
                        if (word2.charAt(i + 1) != ' ') { // чтобы она считала именно какк разделение слов, а не сами пробелы
                            countWords++;
                        }
                    }
                }
            }

            System.out.println(word.trim() + " -> " + countWords);
        }
    }

    public static void twelve() {
        String word = "banana";
        char mostChar = ' ';
        int maxCount = 0;

        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == current) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mostChar = current;
            }
        }

        System.out.println(word + " -> " + mostChar + " (" + maxCount + ")");
    }

    public static void homeworkA() {
        String password = "MyPassword1";
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                hasUpper = true;
            } else if (ch >= 'a' && ch <= 'z') {
                hasLower = true;
            } else if (ch >= '0' && ch <= '9') {
                hasDigit = true;
            }
        }

        boolean isValid = password.length() >= 8 && hasUpper && hasLower && hasDigit;
        System.out.println(password + " -> " + isValid);
    }

    public static void homeworkB() {
        String word = "JAVA";
        String encoded = "";

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == 'Z') {
                encoded += 'A';
            } else if (ch >= 'A' && ch < 'Z') {
                encoded += (char) (ch + 1);
            } else {
                encoded += ch;
            }
        }

        System.out.println(word + " -> " + encoded);
    }

    public static void homeworkC() {
        String word = "banana";
        String seen = "";

        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            boolean alreadyPrinted = false;

            for (int k = 0; k < seen.length(); k++) {
                if (seen.charAt(k) == current) {
                    alreadyPrinted = true;
                }
            }

            if (!alreadyPrinted) {
                int count = 0;
                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == current) {
                        count++;
                    }
                }
                seen += current;
                System.out.print(current + ":" + count + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        tenhelper("Хакер в реках");
    }
}

