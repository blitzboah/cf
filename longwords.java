import java.util.Scanner;

public class longwords {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    String[] words = new String[n];

    for (int i = 0; i < n; i++) {
      words[i] = sc.next();
    }

    for (int i = 0; i < words.length; i++) {
      String word = words[i];

      int wordLen = word.length();
      if (wordLen <= 10) {
        System.out.println(word);
        continue;
      }

      word = words[i].charAt(0) + String.valueOf(wordLen - 2) + words[i].charAt(wordLen-1);
      System.out.println(word);
    }
    sc.close();
  }
}
