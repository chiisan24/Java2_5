import java.util.Random;
import java.util.Scanner;



public class Exp5_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		
		System.out.println("サイコロを降りますか");
		String n = sc.nextLine();

		if(n. equals("Y")) {
			
			int ram = random.nextInt(6)+1;
			System.out.println("出た目は：" +ram);

		}else if(n.equals("n")) {
			System.out.println("ゲームを終了します");
			
		}else {
			System.out.println("ｙかｎを入力してください");
		}
		sc.close();
	
	}

}
