class Solution {
    public String multiply(String num1, String num2) {
        int n = num1.length();
        int m = num2.length();

        if (num1.equals("0") || num2.equals("0")) return "0";

        int[] result = new int[n + m];

        for(int i=n-1; i>=0; i--){
            for(int j=m-1; j>=0; j--){
                int digit1 = num1.charAt(i) - '0';
                int digit2 = num2.charAt(j) - '0';

                int multiply = digit1 * digit2;

                int multiIdx = i + j + 1;
                int carryIdx = i + j;

                int sum = multiply + result[multiIdx];

                result[multiIdx] = sum % 10;
                result[carryIdx] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int digit : result){
            if(sb.length() == 0 && digit == 0){
                continue;
            }

            sb.append(digit);
        }

        return sb.toString();
    }
}