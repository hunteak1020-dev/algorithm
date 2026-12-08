import java.io.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int re = Integer.parseInt(br.readLine());
    	int[] arr = new int[re];
    	for (int i=0; i<re; i++) {
    		String oper =br.readLine();
    		int count = oper.length();
    		int num=0;
    		
    		for(int j=0; j<count; j++) {
    			
    			
    			
    			if (oper.charAt(j) == 'O') {
    				num++;
    				arr[i]+=num;
    			}
    			else if(oper.charAt(j)=='X') {
    				num=0;
    				
    			}
    			
    			
    			
    			
    		}
    	
    		
    		
    	}
    	for (int x : arr) {  	
    		System.out.println(x);
    	}

    }
}