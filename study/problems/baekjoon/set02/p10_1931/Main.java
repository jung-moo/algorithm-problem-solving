package study.problems.baekjoon.set02.p10_1931;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

  static class Meeting implements Comparable<Meeting> {

    int start;
    int end;

    public Meeting(int start, int end) {
      this.start = start;
      this.end = end;
    }

    @Override
    public int compareTo(Meeting o) {
      if (this.end == o.end) {
        return Integer.compare(start, o.start);
      }
      return Integer.compare(end, o.end);
    }

  }

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;

    int N = Integer.parseInt(br.readLine());
    List<Meeting> meetings = new ArrayList<>();

    for (int i = 0; i < N; i++) {
      st = new StringTokenizer(br.readLine());
      int start = Integer.parseInt(st.nextToken());
      int end = Integer.parseInt(st.nextToken());
      meetings.add(new Meeting(start, end));
    }

    Collections.sort(meetings);

    int beforeMeetingEndTime = 0;
    int answer = 0;

    for (Meeting m : meetings) {
      if (m.start < beforeMeetingEndTime) continue;
      answer++;
      beforeMeetingEndTime = m.end;
    }

    System.out.print(answer);

  }

}