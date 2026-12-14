import java.util.*;
import java.io.*;

public class sumOfFourValues{

    public static void main(String[] args){
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n, sum;
        n = sc.nextInt();
        sum = sc.nextInt();

        int arr[] = new int[n];

        for(int i = 0; i < n; i ++){
            arr[i] = sc.nextInt();
        }

        HashMap<Long, int[]> sumMap = new HashMap<>();

         for(int i = 0; i < n; i ++){
            for(int j = i + 1; j < n; j ++){
                sumMap.put((long)arr[i] + arr[j], new int[]{i, j});
            }
        }

        for(int i = 0; i < n; i ++){
            for(int j = i + 1; j < n; j ++){
                long need = sum - arr[i] - arr[j];

                if(sumMap.containsKey(need)){
                    int index[] = sumMap.get(need);

                    if(index[0] != i && index[0] != j && index[1] != i && index[1] !=j){
                        out.println((i + 1) + " " + (j + 1) + " " + (index[0] + 1) + " " + (index[1] + 1));
                        out.flush();
                        return;
                    }
                }
            }
        }

        out.println("IMPOSSIBLE");

        out.flush();

       
    }

     static class FastReader {
      
        // BufferedReader to read input
        BufferedReader b;
      
        // StringTokenizer to tokenize input
        StringTokenizer s; 

        // Constructor to initialize BufferedReader
        public FastReader() {
            b = new BufferedReader(new InputStreamReader(System.in));
        }

        // Method to read the next token as a string
        String next() {
            while (s == null || !s.hasMoreElements()) {
                try {
                    s = new StringTokenizer(b.readLine());
                } catch (IOException e) {
                    e.printStackTrace(); 
                }
            }
            return s.nextToken();
        }

        // Method to read the next token as an integer
        int nextInt() { 
            return Integer.parseInt(next()); 
        }

        // Method to read the next token as a long
        long nextLong() { 
            return Long.parseLong(next()); 
        }

        // Method to read the next token as a double
        double nextDouble() { 
            return Double.parseDouble(next()); 
        }

        // Method to read the next line as a string
        String nextLine() {
            String str = "";
            try {
                if (s.hasMoreTokens()) {
                    str = s.nextToken("\n");
                } else {
                    str = b.readLine();
                }
            } catch (IOException e) {
                e.printStackTrace(); 
            }
            return str;
        }
    }
}