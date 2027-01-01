import java.io.*;
import java.util.*;


class Mystack{
	int top = 0;
	int[] arr = new int[10000];
	
	void push(int a) {
		arr[top] = a;
		top++;
	}
	int pop() {
		if (top == 0) {
			return -1;
		}
		else {
			int temp=0;
			temp = top-1;
			top--;
			return arr[temp];
			
		}
		
		
	}
	int size() {
		return top;
	}
	
	int empty() {
		if (top==0) return 1;
		else return 0;
	}
	int top() {
		if(top != 0) {
			return arr[top-1];
		}
		else {
			return -1;
		}
	}
}
public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N = Integer.parseInt(br.readLine());
    	Mystack a = new Mystack();
    	StringBuilder sb = new StringBuilder();
    	for(int i=0; i<N; i++) {
    		
    		StringTokenizer st = new StringTokenizer(br.readLine());
    		String inst = st.nextToken();
    		
    		
    		if(inst.equals("push")) {
    			int parameter = Integer.parseInt(st.nextToken());
    			a.push(parameter);
    		}
    		else if(inst.equals("pop")) {
    			
    			sb.append(a.pop()).append("\n");
    		}
    		else if(inst.equals("size")) {
    			
    			sb.append(a.size()).append("\n");
    			
    		}
    		else if(inst.equals("top")){
    			
    			sb.append(a.top()).append("\n");
    		}
    		else if(inst.equals("empty")) {
    			
    			sb.append(a.empty()).append("\n");
    		}
    	}
    	
    	System.out.println(sb);
    
    	
    }
}