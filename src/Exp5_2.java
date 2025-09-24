
public class Exp5_2 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		
		if(args.length < 3) {
			System.out.println("整数を３つ指定してください");
			System.out.println("プログラムを終了します");
			return;
		}
		int sum = 0;
		int num = 0;
		
		for(int i = 0; i< args.length; i++) {
			num = Integer.parseInt(args[i]);
			sum += num;
		}
		/*int num = Integer.parseInt(args[0]);
		int num1 = Integer.parseInt(args[1]);
		int num2 = Integer.parseInt(args[2]);*/
		
		System.out.println(sum);
		
		

	}

}
