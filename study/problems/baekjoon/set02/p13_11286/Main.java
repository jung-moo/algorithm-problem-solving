package study.problems.baekjoon.set02.p13_11286;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class Main {

  static class Num implements Comparable<Num> {

    int num;
    int abs;

    public Num(int num) {
      this.num = num;
      this.abs = Math.abs(num);
    }

    @Override
    public int compareTo(Num o) {
      if (this.abs == o.abs) {
        return Integer.compare(this.num, o.num);
      }
      return Integer.compare(this.abs, o.abs);
    }

  }

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int N = Integer.parseInt(br.readLine());
    PriorityQueue<Num> pq = new PriorityQueue<>();
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < N; i++) {
      int num = Integer.parseInt(br.readLine());
      if (num == 0) {
        if (pq.isEmpty()) {
          sb.append(0).append('\n');
        } else {
          sb.append(pq.poll().num).append('\n');
        }
      } else {
        pq.add(new Num(num));
      }
    }

    System.out.print(sb);

  }

}