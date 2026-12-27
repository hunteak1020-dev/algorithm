import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	int a = Integer.parseInt(st.nextToken());
    	int b = Integer.parseInt(st.nextToken());
    	StringBuilder sb = new StringBuilder();
    	int square = a*b;
    	
    	int temp = 1;
    	if(a>b) {
    		while(a%b != 0) {
    		temp = a%b;
    		a=b;
    		b=temp;
    		
    		}
    		a=square/b;
    		sb.append(b);
    		sb.append("\n");
    		sb.append(a);
    		
    	}
    	else {
    		while(b%a != 0) {
    			temp = b%a;
    			b=a;
    			a=temp;
    		}
    		b=square/a;
    		sb.append(a);
    		sb.append("\n");
    		sb.append(b);
    	}
    	System.out.println(sb);
    	
    	
    	
    	
    }
}