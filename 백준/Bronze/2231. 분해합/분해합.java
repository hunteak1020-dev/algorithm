import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	
    	int N = Integer.parseInt(br.readLine());
    	int count = N;
    	
    	int creator = 0;
    	while(count!=0) {
    		String M=Integer.toString(count-1);
    		
    		int sum=0;
    		for(int i=0; i<M.length(); i++) {
    		
    			sum+=M.charAt(i)-'0';
    			
    		}
    		sum+=Integer.parseInt(M);
    		count-=1;
    		
    		if(sum==N) {
        		creator=count;
        	}
    		
    		
    		
    		
    		
    	}
    	System.out.println(creator);
    	
    	
    	
    	
    	
    }
}
