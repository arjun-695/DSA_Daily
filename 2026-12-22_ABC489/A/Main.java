// Problem A: Advent Calendar — https://atcoder.jp/contests/abc489/tasks/abc489_a

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st = new StringTokenizer("");
    private static final StringBuilder out = new StringBuilder();

    private static String next() throws IOException {
        while (!st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    private static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    private static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    private static void solve() throws IOException {
        int d = nextInt();
        int TotalDoors = 24;
        int OpenDoors = d;
        int ClosedDoors = TotalDoors - OpenDoors;
        out.append(ClosedDoors).append("\n");
    }

    public static void main(String[] args) throws IOException {
        solve();
        System.out.print(out.toString());
    }
}
