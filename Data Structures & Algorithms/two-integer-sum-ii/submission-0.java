class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // compare current and all other
        for(int i=0; i<numbers.length; i++) {
            for(int j=0; j<numbers.length; j++) {
                if(i==j) continue;
                if(numbers[i] + numbers[j] == target) {
                    return new int[] { i+1, j+1 };
                }
            }
        }

        return new int[] { 0,0 };
    }
}
