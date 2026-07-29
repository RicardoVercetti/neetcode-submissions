class Solution {
    public int search(int[] nums, int target) {
        int startCap = 0;
        int endCap = nums.length;
        int mid = nums.length / 2;
        System.out.println("fpos: " + startCap + ", " + mid + ", " + endCap);

        while (startCap < endCap) {
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) { // look left
                endCap = mid - 1;
                mid = ((endCap - startCap) / 2) + startCap;
                        System.out.println("fposa: " + startCap + ", " + mid + ", " + endCap);
            } else {            // look right
                startCap = mid + 1;
                mid = ((endCap - startCap) / 2) + startCap;
                        System.out.println("fposb: " + startCap + ", " + mid + ", " + endCap);
            }

            if (mid < nums.length && nums[mid] == target) return mid;
        }
        return -1;
    }
}
