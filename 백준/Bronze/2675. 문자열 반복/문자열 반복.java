import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int count = Integer.parseInt(br.readLine());
    	StringBuilder sb = new StringBuilder();
    	
    	for(int i =0; i<count; i++) {
    		StringTokenizer st = new StringTokenizer(br.readLine());
    		int innerCount=Integer.parseInt(st.nextToken());
    		String p = st.nextToken();
    		for(int j=0; j<p.length(); j++) {
    			for(int k = 0; k<innerCount; k++) {
    					sb.append(p.charAt(j));
    			}
    			
    		}
    		sb.append("\n");
    	}
    	System.out.println(sb);

    }
}