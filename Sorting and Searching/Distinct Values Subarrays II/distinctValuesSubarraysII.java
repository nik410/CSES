import java.util.*;
import java.io.*;

public class distinctValuesSubarraysII{

    public static void main(String[] args){
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n, k;
        n = sc.nextInt();
        k = sc.nextInt();

        int arr[] = new int[n];

        for(int i = 0; i < n; i ++){
            arr[i] = sc.nextInt();
        }

        int l = 0, r = 0;

        long ans = 0;

        HashMap<Integer, Integer> valFreqMap = new HashMap<>();

        while(r < n){
            valFreqMap.put(arr[r], valFreqMap.getOrDefault(arr[r], 0) + 1);
            
            while(l <= r && valFreqMap.size() > k){
                int freq = valFreqMap.get(arr[l]);

                if(freq == 1){
                    valFreqMap.remove(arr[l]);
                }
                else{
                    valFreqMap.put(arr[l], freq - 1);
                }

                l ++;
            }

            ans += r - l + 1;

            r ++;

        }

        out.println(ans);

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