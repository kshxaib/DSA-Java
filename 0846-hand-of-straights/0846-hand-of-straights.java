class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }

        TreeMap<Integer, Integer> countMap = new TreeMap<>();
        for(int card : hand){
            countMap.put(card, countMap.getOrDefault(card, 0) +1);
        }

        while(!countMap.isEmpty()){
            int start = countMap.firstKey();

            for(int i=0; i<groupSize; i++){
                int currCard = start + i;
                int currCount = countMap.getOrDefault(currCard, 0);

                if(currCount == 0){
                    return false;
                }

                countMap.put(currCard, currCount -1);

                if(countMap.get(currCard) == 0){
                    countMap.remove(currCard);
                }
            }
        }
        return true;
    }
}