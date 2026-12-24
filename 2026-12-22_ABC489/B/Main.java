// Problem B: Matchups — https://atcoder.jp/contests/abc489/tasks/abc489_b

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
        int N = nextInt();
        int M  = nextInt();
        int ans = 0;
        boolean[][] freq = new  boolean[N+1][N+1];
        for(int i = 0; i < M; i++){
            int A = nextInt();
            int B= nextInt();  
            if (!freq[A][B]){
                freq[A][B] = true;
                freq[B][A] = true;
                ans += 1;
            }
        }
        out.append(ans).append("\n");
    }

    public static void main(String[] args) throws IOException {
        solve();
        System.out.print(out.toString());
    }
}
