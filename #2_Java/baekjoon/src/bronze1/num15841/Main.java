package bronze1.num15841;

// 필요한 패키지 불러오기
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;

// Main 클래스 정의
public class Main {
	
	// 최대로 주어질 수 있는 시간을 저장할 상수 MAX_HOUR 초기화
	static final int MAX_HOUR = 490;
	
	// ----------------------------------------------------------------------------------------------------
	
	// main() 메서드 정의
	public static void main(String[] args) throws IOException {
		
		// BufferedReader 및 BufferedWriter 객체를 불러와 각 변수에 할당
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
		
		// 시간에 따라 감염된 소의 수를 저장할 배열 counts 초기화
		BigInteger[] counts = new BigInteger[MAX_HOUR + 1];
		
		// 처음과 1시간이 지났을 때 감염된 소의 수를 초기화
		counts[0] = BigInteger.ZERO;
		counts[1] = BigInteger.ONE;
		
		// for 반복문을 사용해 각 시간에 따라 감염된 소의 수를 갱신
		for (int h = 2; h <= MAX_HOUR; h++)
			counts[h] = counts[h - 1].add(counts[h - 2]);
		
		// while 반복문을 사용해 각 줄을 순회
		while (true) {
			
			// readLine() 및 parseInt() 메서드를 사용해 입력 받은 시간을 변수 hour에 할당
			int hour = Integer.parseInt(in.readLine());
			
			// 모든 줄을 순회한 경우 반복문 탈출
			if (hour == -1)
				break;
			
			// write() 메서드를 사용해 정해진 형식으로 해당 시간에 감염된 소의 수를 출력
			out.write("Hour " + hour + ": " + counts[hour] + " cow(s) affected\n");
		}
		
		// close() 메서드를 사용해 각 객체 종료
		in.close();
		out.close();
	}
}