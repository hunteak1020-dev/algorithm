import java.io.*;

import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int count=Integer.parseInt(br.readLine());
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	
    	int num=Integer.parseInt(st.nextToken());
    	
    	int[] arr = new int[count];
    	arr[0] = num;
    	
    	for(int i=1; i<count; i++) {
    		int p=Integer.parseInt(st.nextToken());
    		arr[i]=p;
    		
    		
    		if (p>num) num=p;
    		
    	}
    	double m=0;
    	for(int i=0; i<count; i++) {
    		double severel = arr[i];
    		
    		m+=severel/num*100;
    		
    	}
    	double average=m/count;
    	System.out.print(average);
    	

    }
}