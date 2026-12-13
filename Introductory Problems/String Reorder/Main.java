import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        String s = sc.next();

        int len = s.length();

       
        int maxOccurance = 0;

        int charFreq[] = new int[26];

        for(char c: s.toCharArray()){
            charFreq[c - 'A'] ++;
            maxOccurance = Math.max(maxOccurance,charFreq[c - 'A']);
        }

        if (maxOccurance > (len + 1) / 2) {
            out.println("-1");
            out.flush();
            return;
        }


        StringBuilder stb = new StringBuilder();

        char prev = '-';

        for(int i = 0; i < len; i ++){
            for(int j = 0; j < 26; j ++){
                if(charFreq[j] == 0 || prev == 'A' + j)continue;

                charFreq[j] --;

                int remain = len - i - 1;
                int maxFreq = 0;

                for(int k = 0; k < 26; k ++){
                    maxFreq = Math.max(maxFreq, charFreq[k]);
                }

                if(maxFreq <= (remain + 1) / 2){
                    stb.append((char)('A' + j));
                    prev = (char)('A' + j);
                    break;
                }

                charFreq[j] ++;

            }
        }

        out.println(stb.toString());

        out.close();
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