// class Solution {
//     public String multiply(String num1, String num2) {
//         long  n1 = Integer.parseInt(num1);
//         long  n2 = Integer.parseInt(num2);

//         return String.valueOf(n1 * n2);
//     }
// }


class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();
        int[] res = new int[m + n];
        
        for (int i = m - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for (int j = n - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                
                int sum = (d1 * d2) + res[i + j + 1];
                res[i + j + 1] = sum % 10;
                res[i + j] += sum / 10;    
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : res) {
            if (!(sb.length() == 0 && digit == 0)) {
                sb.append(digit);
            }
        }

        return sb.toString();
    }
}
