import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int max=0;
    	int index=1;
    	int finalIndex = 0;
    	for(int i=1; i<=9; i++) {
    		int num=Integer.parseInt(br.readLine());
    		if (num>max) {
    			max=num;
    			finalIndex=index;
    		}
    		index++;
    		
    		
    	}
    	StringBuilder sb = new StringBuilder();
    	sb.append(max).append("\n").append(finalIndex);
    	System.out.print(sb);
    	
    	

    }
}