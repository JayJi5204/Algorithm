import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {

		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());

		int A=Integer.parseInt(st.nextToken());
		int B=Integer.parseInt(st.nextToken());

		if(A<=B){
			for(int i=A;i<=B;i++){
				for(int j=1;j<10;j++){
					System.out.printf("%d * %d = %d\n",i,j,i*j);
				}
				System.out.println();
			}
		}else{
			for(int i=A;i>=B;i--){
				for(int j=1;j<10;j++){
					System.out.printf("%d * %d = %d\n",i,j,i*j);
				}
				System.out.println();
			}
		}

	}
}