package consoleSample;

import java.util.Scanner;

public class ConsoleSample {
	public static void main(String[] args) {
		// 文字列の読み込み && 入力チェック
		String inputStr = inputStr();
		
		int sum = 0; // 合計値
		int count = 0; // 回数
		int len = inputStr.length();// 受け取った文字列の長さ
		int previousNum = Character.getNumericValue(inputStr.charAt(len - 1)); //最初の「直前の数値」は文字列の最後の文字 // 直前の数値
		int currentNum; // 処理をする数値

		for (int i = 0; i < len; i++) {
			currentNum = Character.getNumericValue(inputStr.charAt(i));; // 比較する現在の文字
			// 現在の数値が直前の数値より小さい場合、足し合わせる
			if (currentNum < previousNum) {
				sum += currentNum;
				count++;
			}
			previousNum = currentNum;
		}
		System.out.println("合計： " + sum);
		System.out.println("回数： " + count);
	}
	
	// 入力読み込み
	public static String inputStr() {
		Scanner scanner = new Scanner(System.in);
		String inputStr;
		while (true) {
			System.out.println("数値を入力してください：");
			inputStr = scanner.nextLine(); // 行ごと取得
			if(validate(inputStr)) {
				break;
			}
		}
		scanner.close();
		return inputStr ; // 入力チェックOKの文字列を返す
	}

	// 入力チェック
	public static boolean validate(String inputStr) {
		// 空文字チェック
		if (inputStr.isEmpty()) {
			System.out.println("0-9までの数値を入力してください。");
			return false;
		}
		// 数値以外の文字が含まれているかチェック("[0-9]+" → 0-9までの数字が1回以上続く)
		if (inputStr.matches("[0-9]+") == false) {
			System.out.println("数値のみを入力してください。");
			return false;
		}
		return true;
	}
}
