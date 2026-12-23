class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int carry = 1;

        for(int i=n-1; i>=0; i--){
            int sum = carry + digits[i];

            digits[i] = sum % 10;
            carry = sum / 10;
        }

        if(carry == 1){
            int ans[] = new int[n +1];
            ans[0] = 1;
            return ans;
        }

        return digits;
    }
}