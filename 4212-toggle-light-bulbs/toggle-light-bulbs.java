class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> an = new ArrayList<>();

        for (int bulb : bulbs) {
            if (an.contains(bulb)) {
                an.remove(Integer.valueOf(bulb));
            } else {
                an.add(bulb);
            }
        }

        Collections.sort(an);

        return an;
    }
}