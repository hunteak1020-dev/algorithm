import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	String word = br.readLine();
    	StringBuilder sb = new StringBuilder();
    	int[] arr = new int[26];
    	for(int i=0; i<26; i++) {
    		arr[i]=-1;
    	}
    	
    	int len = word.length();
    	for (int i =0; i<len; i++) {
    		
    		if(arr[word.charAt(i)-'a']==-1) {
    			arr[word.charAt(i)-'a']=i;
    		} //word.charAt(0)이 a면 'a' - 'a'니까 0 즉 arr[0]
    	}
    	
    	
    	for(int x: arr) {
    		sb.append(x);
    		sb.append(" ");
    	}
    	
    	System.out.println(sb);
    	

    }
}