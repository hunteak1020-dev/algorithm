import java.io.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int a = Integer.parseInt(br.readLine());
    	int b = Integer.parseInt(br.readLine());
    	int c =	Integer.parseInt(br.readLine());
    	String num = Integer.toString(a*b*c);
    	int index=num.length();
    	StringBuilder sb = new StringBuilder();
    	int[] count = new int [10];
    	for(int i =0; i<index; i++) { 
    		switch(num.charAt(i)) {          //count[num.charAt(i) - '0']++; 로 한줄로 표현가능, 다음엔 이렇게 해보기
    		case('0'): count[0]++; break;
    		case('1'): count[1]++; break;
    		case('2'): count[2]++; break;
    		case('3'): count[3]++; break;
    		case('4'): count[4]++; break;
    		case('5'): count[5]++; break;
    		case('6'): count[6]++; break;
    		case('7'): count[7]++; break;
    		case('8'): count[8]++; break;
    		case('9'): count[9]++; break;
    		}
    		
    	}
    	for (int x: count) {
    		sb.append(x);
    		sb.append("\n");
    	}
    	System.out.println(sb);
    	

    }
}