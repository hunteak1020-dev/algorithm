import java.io.*;
import java.util.*;


class Que {
	int[] arr = new int[10000];
	
	
	int front=0;
	int rear=0;
	
	void push(int a) {
		arr[rear] = a;
		rear++;
	}
	
	int pop() {
		if(front < rear) {
			int temp=0;
			temp = arr[front];
			arr[front] =0; 
			front++;
			return temp;
			
		}
		else return -1;
			
	}
	
	int size() {
		return rear-front;
	}
	
	int empty() {
		if(rear != front) return 0;
		else return 1;
	}
	
	int front() {
		if (front != rear) return arr[front];
		else return -1;
		
		
	}
	int back() {
		if (front != rear) return arr[rear-1];
		else return -1;
	}
}
public class Main {
    public static void main(String[] args) throws IOException {
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	int N = Integer.parseInt(br.readLine());
    	StringBuilder sb = new StringBuilder();
    	
    	Que q = new Que();
    	for(int i=0; i<N; i++) {
    		StringTokenizer st = new StringTokenizer(br.readLine());
    		String inst = st.nextToken();
    		if(inst.equals("push")) q.push(Integer.parseInt(st.nextToken()));
    		else if(inst.equals("pop")) sb.append(q.pop()).append("\n");
    		else if(inst.equals("size")) sb.append(q.size()).append("\n");
    		else if(inst.equals("empty")) sb.append(q.empty()).append("\n");
    		else if(inst.equals("front")) sb.append(q.front()).append("\n");
    		else if(inst.equals("back")) sb.append(q.back()).append("\n");
    	}
    	System.out.println(sb);
    }
}