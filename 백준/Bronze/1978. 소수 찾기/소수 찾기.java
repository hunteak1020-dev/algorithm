import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int count =Integer.parseInt(br.readLine());
    	int answer=0;
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	for (int i=0; i<count; i++) {
    		
    		int num=Integer.parseInt(st.nextToken());
    		int divisor=2;
    		for(int j=2;num>=j*j;j++) {
    		
    			if(num%j==0) {
    				
    				divisor++;
    				
    			}
    			
    			
    		}
    		if (num==1) {
    			continue;
    		}
    		if(divisor==2) {
				answer++;
			}
    	}
    	System.out.println(answer);
    	
    	
    }
}