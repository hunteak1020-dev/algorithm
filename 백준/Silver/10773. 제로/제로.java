import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N = Integer.parseInt(br.readLine());
    	int sum =0;
    	int[] arr = new int[N];
    	int top = 0;
    	for(int i=0; i<N; i++) {
    		
    		int num = Integer.parseInt(br.readLine());
    		if(num != 0) {
    			arr[top]=num;
    			top++;
    		}
    		else {
    			
    			arr[top-1] = 0;
    			top--;
    		}
    		
    	}
    	for (int i=0; i<N; i++) {
    		if (arr[i] != 0) {
    			sum+=arr[i];
    		}
    	}
    	System.out.println(sum);
    	
    }
}