class Solution {
    public boolean isAnagram(String s, String t) {

        //check length
        if(s.length() != t.length()){
            return false;
        }

        //convert string to char array
        char[] sSort = s.toCharArray();
        char[] tSort = t.toCharArray();
   
        //sort the array
        Arrays.sort(sSort);
        Arrays.sort(tSort);
        
        return Arrays.equals(sSort, tSort);
    }
}
