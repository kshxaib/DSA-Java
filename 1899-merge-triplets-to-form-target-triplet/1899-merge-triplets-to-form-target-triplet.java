class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int n = triplets.length;

        for (int i = 0; i < n; i++) {
            if (triplets[i][0] > target[0] || triplets[i][1] > target[1] || triplets[i][2] > target[2]) {
                continue;
            }

            int[] newTriplet = triplets[i].clone();

            if (Arrays.equals(newTriplet, target)) {
                return true;
            }

            for (int j = i + 1; j < n; j++) {
                if (triplets[j][0] > target[0] || triplets[j][1] > target[1] || triplets[j][2] > target[2]) {
                    continue;
                }

                for (int k = 0; k < 3; k++) {
                    newTriplet[k] = Math.max(newTriplet[k], triplets[j][k]);
                }

                if (Arrays.equals(newTriplet, target)) {
                    return true;
                }
            }
        }

        return false;
    }
}
