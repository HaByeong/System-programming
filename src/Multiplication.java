import java.math.BigInteger;

public class Multiplication {

    public static String bigMult(String a, String b) {
        if (a.equals("0") || b.equals("0")) return "0";

        int n1 = a.length();
        int n2 = b.length();
        int[] num1 = new int[n1];
        int[] num2 = new int[n2];

        for (int i = 0; i < n1; i++) num1[i] = a.charAt(n1 - 1 - i) - '0';
        for (int i = 0; i < n2; i++) num2[i] = b.charAt(n2 - 1 - i) - '0';

        int[] result = new int[n1 + n2];

        for (int i = 0; i < n1; i++) {
            int carry = 0;
            for (int j = 0; j < n2; j++) {
                int temp = result[i + j] + num1[i] * num2[j] + carry;
                result[i + j] = temp % 10;
                carry = temp / 10;
            }
            if (carry > 0) result[i + n2] += carry;
        }

        StringBuilder sb = new StringBuilder();
        int idx = result.length - 1;
        while (idx > 0 && result[idx] == 0) idx--;
        while (idx >= 0) sb.append(result[idx--]);

        return sb.toString();
    }

    public static String toHex(String decimalStr) {
        BigInteger bigInt = new BigInteger(decimalStr);
        return bigInt.toString(16).toUpperCase();
    }

    public static void main(String[] args) {
        String numA = "100000";
        String numB = "100000";

        System.out.println("프로그램 시작");
        System.out.println("입력 A: " + numA);
        System.out.println("입력 B: " + numB);

        String result10 = bigMult(numA, numB);
        System.out.println("\n[결과 - 10진수]");
        System.out.println(result10);

        String result16 = toHex(result10);
        System.out.println("\n[결과 - 16진수]");
        System.out.println("0x" + result16);

        System.out.println("끝");
    }
}