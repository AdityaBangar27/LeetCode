class Solution {
    public char findTheDifference(String s, String t) {
        // HashMap<Character, Integer> map = new HashMap<>();

        // for (int i = 0; i < t.length(); i++) {
        //     if (map.containsKey(t.charAt(i))) {
        //         map.put(t.charAt(i), map.get(t.charAt(i)) + 1);
        //     } else {
        //         map.put(t.charAt(i), 1);
        //     }
        // }

        // for (int i = 0; i < s.length(); i++) {
        //     if (map.containsKey(s.charAt(i))) {
        //         map.put(s.charAt(i), map.get(s.charAt(i)) - 1);
        //     }
        // }

        // for (char ch : map.keySet()) {
        //     if (map.get(ch) == 1) {
        //         return ch;
        //     }
        // }

        // return ' ';

        int sum = 0;
        for(int i = 0; i < t.length();i ++){
            sum += t.charAt(i);
        }

        for(int i = 0; i < s.length(); i++){
            sum -= s.charAt(i);
        }

        return (char) sum;
    }
}