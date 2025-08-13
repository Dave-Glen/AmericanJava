package numbers;

public class JavaNumbers {

	public static void main(String[] args) {
		
		
		System.out.println("----------------------Octal Numbers-----------------------");
		
		int octalNumber1 = 015; // will be stored as 13
		int octalNumber2 = 0104; // stored as 68 in decimal
		int sumOctalNumbers = octalNumber1 + octalNumber2;// 81 in decimal
		
		System.out.println("octalNumber1 in decimal: " + octalNumber1);
		System.out.println("octalNumber2 in decimal: " + octalNumber2);
		System.out.println("result in decimal: " + sumOctalNumbers);
		System.out.println("result as octal: " + Integer.toOctalString(sumOctalNumbers));

		
		System.out.println("------------------Hexadecimal Numbers----------------------------");
		
		int hex1 = 0x1B0;//432d
		int hex2 = 0x2F;//47d
		int sumHex = hex1 + hex2;//479d
		
		
		System.out.println("hex1 in decimal: " + hex1);
		System.out.println("hex2 in decimal: " + hex2);
		System.out.println("result in decimal: " + sumHex);
		System.out.println("result as hexadecimal: " + Integer.toHexString(sumHex));

		
		
		System.out.println("------------------Binary Numbers----------------------------");
		
		int bi1 = 0b1001; //9d
		int bi2 = 0b1011; //11d
		int sumBi = bi1 + bi2; //20
		
		System.out.println("bi1 in decimal: " + bi1);
		System.out.println("bi2 in decimal: " + bi2);
		System.out.println("result in decimal: " + sumBi);
		System.out.println("sumBi as binary: " + Integer.toBinaryString(sumBi));

		
		
		
		
		
		
	}

}
