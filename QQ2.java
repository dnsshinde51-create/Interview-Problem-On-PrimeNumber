package problem;

//Prime number using an array

public class QQ2 {
	
	public static void main(String[] args) {

			int[] num = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };

			for (int i = 0; i < num.length; i++) {
				int count = 0;

				for (int j = 1; j <= num[i]; j++) {
					if (num[i] % j == 0) {
						count++;
					}
				}

				if (count == 2) {

					System.out.println(num[i]);
				}
			}
		}
	}


