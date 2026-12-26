class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, String> map = new HashMap<>();

        for (int bulb : bulbs) {
            if (map.containsKey(bulb)) {
                if ("ON".equals(map.get(bulb))) {
                    map.remove(bulb);
                } else {
                    map.put(bulb, "ON");
                }
            } else {
                map.put(bulb, "ON");
            }
        }

        for (int bulb : map.keySet()) {
            ans.add(bulb);
        }

        Collections.sort(ans);
        return ans;
    }
}
