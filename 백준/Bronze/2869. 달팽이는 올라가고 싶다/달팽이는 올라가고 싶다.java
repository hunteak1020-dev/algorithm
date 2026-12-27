import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	
    	int countDay=0;
    	int A = Integer.parseInt(st.nextToken());
    	int B = Integer.parseInt(st.nextToken());
    	int V = Integer.parseInt(st.nextToken());
    	
    	if(A>=V) {
    		countDay=1;
    		
    	}
    	else if((V-A)<(A-B)) {
    		countDay=2;
    	}
    	else {
    		if((V-A)%(A-B)!=0) {
    			countDay=((V-A)/(A-B))+1+1;
    		}
    		else {
    		countDay=((V-A)/(A-B))+1;
    		}
    	}

    	System.out.println(countDay);
    	
    	
    }
}