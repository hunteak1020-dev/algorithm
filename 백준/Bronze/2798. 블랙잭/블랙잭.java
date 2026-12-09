import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	int len =Integer.parseInt(st.nextToken());
    	int m = Integer.parseInt(st.nextToken());
    	int[] arr = new int[len];
    	st = new StringTokenizer(br.readLine());
    	
    	for(int i =0; i<len; i++) {
    		arr[i]=Integer.parseInt(st.nextToken());
    		 
    	}
    	
    	int sum=0;
    	for(int i=0; i<len; i++){
    		for(int j=0; j<len; j++) {
    			if (i==j) continue;
    			for(int k=0; k<len; k++) {
    				if (j==k) continue;
    				if (i==k) continue;
    				if ((sum)<(arr[i]+arr[j]+arr[k])&&(m>=(arr[i]+arr[j]+arr[k]))) {
    				sum=arr[i]+arr[j]+arr[k];
    				}
    			}
    		}
    		
    	}
    	
    	System.out.println(sum);

    }
}