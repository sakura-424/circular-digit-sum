package consoleSample;

import java.util.Scanner;

public class ConsoleSample {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("数値を入力してください：");
		String inputStr = scanner.next(); 
		scanner.close();
		int sum; // 合計値
		int count; // 回数
		int len; // 受け取った文字列の長さ
		int previousNum; // 直前の数値
		int currentNum; // 処理をする数値
		
		sum = 0;
		count = 0;
		len = inputStr.length();
		previousNum = Character.getNumericValue(inputStr.charAt(len - 1)); //最初の「直前の数値」は文字列の最後の文字
		for (int i = 0; i < len; i++)
		{
			currentNum = Character.getNumericValue(inputStr.charAt(i));;
			if (currentNum < previousNum)
			{
				sum += currentNum;
				count++;
			}
			previousNum = currentNum;
		}
		System.out.println("合計： " + sum);
		System.out.println("回数： " + count);
	}
}
