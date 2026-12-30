import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N = Integer.parseInt(br.readLine());
    	HashMap<Integer, ArrayList<String>> map = new HashMap<>();
    	StringBuilder sb = new StringBuilder();
    	for (int i =0; i<N; i++) {
    		StringTokenizer st = new StringTokenizer(br.readLine());
    		int age = Integer.parseInt(st.nextToken());
    		String name = st.nextToken();
    		if (!map.containsKey(age)) {
        	    map.put(age, new ArrayList<>());   
        	}
        	map.get(age).add(name);
    		
    	}
    	
    	for(int i=1; i<=200; i++) {
    		if (map.get(i) == null) {
    			continue;
    		}
    		else {
    			ArrayList<String> names = map.get(i);
    			for(String temp: names) {
    				sb.append(i).append(" ").append(temp).append("\n");
    				
    			}
    		}
    		
    	}
    	System.out.println(sb);
    	
    	
    }
}