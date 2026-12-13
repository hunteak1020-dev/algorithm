import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int len = Integer.parseInt(br.readLine());
    	
    	StringBuilder sb = new StringBuilder();
    	for(int i=0; i<len; i++) {
    		StringTokenizer st = new StringTokenizer(br.readLine());
    		String sH = st.nextToken();
    		String sW = st.nextToken();
    		String sN = st.nextToken();
    		
    		
    		int H = Integer.parseInt(sH);
    		int W = Integer.parseInt(sW);
    		int N = Integer.parseInt(sN);
    		
    		int[] arr = new int[2];  // 열로 채워지는 호텔임으로 층수인 H값으로 나눈 몫+1이 열을 가르키고, H로 나누고 남은 나머지가 해당 열의 현재 위치
    		
    		arr[0] = N/H + 1;
    		arr[1] = N%H;
    		if (arr[1] == 0) {arr[0]=N/H; arr[1] = H;}
    		
    		String XX = Integer.toString(arr[0]);
    		String YY = Integer.toString(arr[1]);
    		if (XX.length() == 1) XX ='0'+ XX;
    		
    		
    				
    		sb.append(YY+XX);
    		sb.append("\n");
    		
    		}
    	System.out.println(sb);
    	
    }
}