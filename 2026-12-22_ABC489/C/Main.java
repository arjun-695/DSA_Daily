// Problem C: Meeting Room Reservation — https://atcoder.jp/contests/abc489/tasks/abc489_c

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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

    // O(N.Q) Brute Force Approach
    // private static void solve() throws IOException {
    //     int N = nextInt();
    //     int Q = nextInt();

    //     int[][] rooms = new int[N][2];
    //     int[][] meeting = new int[Q][2];
        
    //     for(int i = 0; i < N; i++){
    //         rooms[i][0] = nextInt();
    //         rooms[i][1] = nextInt();
    //     }   
    //     for(int i = 0; i < Q; i++){
    //         meeting[i][0] = nextInt();
    //         meeting[i][1] = nextInt();
    //         int ans = 0;
    //         for(int j= 0; j < N; j++){
    //             if(rooms[j][0] >= meeting[i][1] || rooms[j][1] <= meeting[i][0]) ans += 1;
    //         }
    //         out.append(ans).append("\n");  
    //     }  

    // O(N + Q) log N Approach 
    private static void solve() throws IOException{
        int N = nextInt();
        int Q = nextInt();

        int[] start = new int[N];
        int[] end = new int[N];

        for(int i = 0; i< N; i++){
            start[i] = nextInt();
            end[i] = nextInt(); 
        }

        Arrays.sort(start);
        Arrays.sort(end);

        for(int i = 0; i < Q; i++){
            int S = nextInt();
            int E = nextInt();
            int ans = countGE(start, E) + countLE(end, S);
            out.append(ans).append("\n");  
        }
    }

        
    private static int countLE(int[] arr, int val){
        int low = 0; int high = arr.length;
        while(low < high){
            int mid = low + (high - low) >> 2;
            if(arr[mid] <= val) low = mid + 1;
            else high = mid;
        }
        return low;
    }
        
    private static int countGE(int[] arr, int val){
        int low = 0; int high = arr.length;
        while(low < high){
            int mid = low + (high - low) >> 2;
            if(arr[mid] < val) low = mid + 1;
            else high = mid;
        }
        return arr.length - low;
    }

    public static void main(String[] args) throws IOException {
        solve();
        System.out.print(out.toString());
    }
}
