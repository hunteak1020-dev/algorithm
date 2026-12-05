import java.io.*;

//오늘 배운점: 글자씩: charAt(i) / sum += c - '0'; ->char끼리 빼면 알아서 int로 변환된다.
public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int count =Integer.parseInt(br.readLine());
    	String s_number = br.readLine();
    	
    	int sum = 0;
    	char z ='0';
    	int zero = (int)z;
    	
    	
    	for(int i=0; i<s_number.length(); i++) {
    		char c = s_number.charAt(i);
    		
    		sum +=(int)c-zero;
    		
    	}
    	
    	System.out.println(sum);

    }
}