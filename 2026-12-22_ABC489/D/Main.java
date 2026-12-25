// Problem D: Christmas Wish Exchange — https://atcoder.jp/contests/abc489/tasks/abc489_d

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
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
        int A[] = new int[N];
        int indegree[] = new int[N + 1];
        for(int i = 0; i < N; i++) {
            A[i] = nextInt();
            indegree[A[i]]++;
        }

        int peeled = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 1; i <= N; i++){
            if(indegree[i] == 0){
                q.offer(i);
                
            }
        }
        while(!q.isEmpty())
        {
              int u = q.poll();
              peeled++;
              int v = A[u - 1];
              indegree[v]--;
              if(indegree[v] == 0){
                q.offer(v);
                
              }
        }
        out.append(N - peeled + "\n");
    }

    public static void main(String[] args) throws IOException {
        solve();
        System.out.print(out.toString());
    }
}
