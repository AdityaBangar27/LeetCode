class Solution {
    public String convertToTitle(int columnNumber) {
        // String str = "";
        // while(columnNumber > 0){
        //     columnNumber--;

        //     int remender = columnNumber % 26;

        //     str = (char)('A' + remender) + str;;

        //     columnNumber = columnNumber / 26;
        // }
        // return str;

        StringBuilder sb = new StringBuilder();
        while(columnNumber > 0){
            columnNumber--;
            int curr = columnNumber%26;
            columnNumber /= 26;
            sb.append((char)(curr+'A'));
        }
        return sb.reverse().toString();
    }
}