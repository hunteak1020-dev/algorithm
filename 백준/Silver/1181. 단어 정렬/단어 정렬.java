
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N = Integer.parseInt(br.readLine());
    	StringBuilder sb = new StringBuilder();
    	ArrayList<String> lists = new ArrayList<>();
    	for(int i=0; i<N; i++) {
    		lists.add(br.readLine());
    	}
    	
    	HashSet<String> set = new HashSet<>(lists);
    	lists = new ArrayList<String>(set);
    	Collections.sort(lists, (a,b)-> {if (a.length()> b.length()) {return a.length()-b.length(); }
    									if (a.length()< b.length()) { return a.length()-b.length(); }
    	
    									if (a.length() == b.length()) {
    										for(int i =0; i<a.length(); i++) {
    											if (a.charAt(i) == b.charAt(i)) continue;
    											return a.charAt(i)-b.charAt(i);
    									}}
    									
    									
    									return 0;
    	
    																});
    	for(int i=0; i<lists.size(); i++) {
    		sb.append(lists.get(i)).append("\n");
    	}
    	System.out.println(sb);
    	
    }
}