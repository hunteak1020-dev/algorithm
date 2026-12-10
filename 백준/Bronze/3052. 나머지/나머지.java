import java.io.*;
import java.util.*;

//처음 아이디어: i번째 나머지를 앞의 i개와 하나씩 비교해 다른 개수를 센다.
//다른 개수 == i (앞의 것과 전부 다름)이면 처음 나온 수 → answer++. count는 i마다 0으로 초기화.
//새로 배운 것: HashSet은 중복을 자동으로 무시해서, 다 넣고 size()만 보면 서로 다른 값 개수.
//(또 다른 방법: 나머지는 0~41뿐이라 boolean[42]에 표시하고 true 개수 세기)
public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int[] arr = new int[10];
    	int[] x = new int[10];
    	for(int i=0; i<10; i++) {
    		arr[i]=Integer.parseInt(br.readLine());
    		
    	}
    	
    	int m=42;
    	
    	for(int i=0; i<10; i++) {
    		x[i]=arr[i]%m;
    	}
    	int count=0;
    	int answer=0;
    	for(int i=0; i<10; i++) {
    		count=0;
    		
    		for(int j=0; j<i; j++) {
    			if (x[i] != x[j]) count++;
    			
    			
    			
    		}
    		if (i == count) answer++;
    	}
    	System.out.println(answer);

    }
}