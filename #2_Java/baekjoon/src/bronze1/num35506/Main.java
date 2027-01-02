package bronze1.num35506;

// 필요한 패키지 불러오기
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

// Main 클래스 정의
public class Main {
	
	// main() 메서드 정의
	public static void main(String[] args) throws IOException {
		
		// BufferedReader 및 BufferedWriter 객체를 불러와 각 변수에 할당
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
		
		// readLine() 및 parseInt() 메서드를 사용해 입력 받은 BOJ 로고의 크기를 변수 size에 할당
		int size = Integer.parseInt(in.readLine());
		
		// for 반복문을 사용해 각 행을 순회
		for (int r = 0; r < 2 * size; r++) {
			
			// for 반복문을 사용해 각 열을 순회
			for (int c = 0; c < 4 * size + 2; c++) {
				
				// 해당 위치가 별을 출력해야 하는 경우인지를 나타내는 변수 isStar 초기화
				boolean isStar = c == 2 * size - r - 1 ||
						(r < size && (c == 3 * size - r || c == 3 * size + r + 2)) ||
						(r >= size && (c == size + r + 1 || c == 5 * size - r + 1));
				
				// write() 메서드를 사용해 해당 위치에 출력해야 할 표시를 출력
				out.write(isStar ? "*" : " ");
			}
			
			// newLine() 메서드를 사용해 줄바꿈을 출력
			out.newLine();
		}
		
		// close() 메서드를 사용해 각 객체 종료
		in.close();
		out.close();
	}
}