class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        String stripedString = s.replaceAll("[^a-zA-Z0-9]","");
        // System.out.println(stripedString);
        char[] arr = stripedString.toCharArray();
        // System.out.println("len : " + arr.length);
        for(int a=arr.length-1; a>=0; a--) {
            sb.append(arr[a]);
        }

        // System.out.println(sb.toString());

        if(sb.toString().equalsIgnoreCase(stripedString)) return true;
        return false;
    }
}
