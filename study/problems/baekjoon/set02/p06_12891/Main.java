package study.problems.baekjoon.set02.p06_12891;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;

    st = new StringTokenizer(br.readLine());
    int S = Integer.parseInt(st.nextToken());
    int P = Integer.parseInt(st.nextToken());
    String dnaString = br.readLine();
    int[] checkArr = new int[4];
    int[] countArr = new int[4];

    st = new StringTokenizer(br.readLine());

    for (int i = 0; i < 4; i++) {
      checkArr[i] = Integer.parseInt(st.nextToken());
    }

    for (int i = 0; i < P - 1; i++) {
      int charIndex = getIndex(dnaString.charAt(i));
      countArr[charIndex]++;
    }

    int answer = 0;

    for (int i = P - 1; i < S; i++) {
      int charIndex = getIndex(dnaString.charAt(i));
      countArr[charIndex]++;
      if(checkCount(countArr, checkArr)) {
        answer++;
      }
      charIndex = getIndex(dnaString.charAt(i - (P - 1)));
      countArr[charIndex]--;
    }

    System.out.print(answer);

  }

  private static int getIndex(char ch) {

    int index = -1;

    if (ch == 'A') {
      index = 0;
    } else if (ch == 'C') {
      index = 1;
    } else if (ch == 'G') {
      index = 2;
    } else {
      index = 3;
    }

    return index;

  }

  private static boolean checkCount(int[] countArr, int[] checkArr) {

    for (int i = 0; i < 4; i++) {
      if (countArr[i] < checkArr[i]) {
        return false;
      }
    }

    return true;

  }

}