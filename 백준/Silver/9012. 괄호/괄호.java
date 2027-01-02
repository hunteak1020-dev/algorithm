import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N =Integer.parseInt(br.readLine());
    	String[] arr = new String[N];
    	StringBuilder sb = new StringBuilder();
    	
    	for(int i=0; i<arr.length; i++) {
    		boolean flag = true;
    		arr[i]= br.readLine();
    		int top = 0;
    		char[] stack = new char[50];
    		for(int j=0; j<arr[i].length(); j++) {
    			if(arr[i].charAt(j) == '(') {
    			stack[top]=arr[i].charAt(j);
    			top++;
    		}
    			else {
    				if(arr[i].charAt(j) == ')' && top==0) {
    					sb.append("NO").append("\n");
    					flag = false;
    					break;
    				}
    				
    					stack[top-1] = 0;
    					top--;
    				
    					
    				}
    			}
    		boolean count =true;
    		
    		if(top != 0) count = false;
    			
    		
    		if (flag == false) continue;
    		if(count == false) sb.append("NO").append("\n");
    		else sb.append("YES").append("\n");
    		
    	}
    	System.out.println(sb);
    	
    }
}