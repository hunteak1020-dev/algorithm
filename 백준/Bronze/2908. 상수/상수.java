import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	StringBuffer sb = new StringBuffer(); //"StringBuilder → int: parseInt(sb.toString()
    	int[] c = new int[2];
    	for (int i =0; i<2; i++) {
    		
    		String a = st.nextToken();
    		for(int j =a.length()-1; j>=0; j--) {
    			sb.append(a.charAt(j)); //비우기: setLength(0) / 뒤집기: reverse()
    			
    		}
    		
    		c[i] = Integer.parseInt(sb.toString());
    		sb.setLength(0);
    	
    	}
    	System.out.println((c[0]>c[1]?c[0]:c[1]));

    }
}
