package study.problems.baekjoon.set02.p12_2178;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

  static int N;
  static int M;
  static char[][] maze;
  static int[][] distance;
  static final int[] DR = {-1, 0, 1, 0};
  static final int[] DC = {0, 1, 0, -1};

  static class Point {

    int row;
    int col;

    public Point(int row, int col) {
      this.row = row;
      this.col = col;
    }

  }

  public static void bfs(Point start) {

    Queue<Point> q = new ArrayDeque<>();
    q.offer(start);
    distance[start.row][start.col] = 1;

    while (!q.isEmpty()) {

      Point now = q.poll();

      for (int i = 0; i < 4; i++) {
        int nextRow = now.row + DR[i];
        int nextCol = now.col + DC[i];
        if (nextRow < 0 || nextRow >= N || nextCol < 0 || nextCol >= M) continue;
        if (distance[nextRow][nextCol] != 0) continue;
        if (maze[nextRow][nextCol] != '1') continue;
        q.offer(new Point(nextRow, nextCol));
        distance[nextRow][nextCol] = distance[now.row][now.col] + 1;
      }

    }

  }

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    maze = new char[N][M];
    distance = new int[N][M];

    for (int i = 0; i < N; i++) {
      maze[i] = br.readLine().toCharArray();
    }

    bfs(new Point(0, 0));

    System.out.print(distance[N-1][M-1]);

  }

}