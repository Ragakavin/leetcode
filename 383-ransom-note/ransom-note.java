class Solution {
    public boolean canConstruct(String  r, String m) {
		if (r.length() > m.length()) 
        return false;
        int[] counter = new int[26];
        
        for (char c : m.toCharArray())
            counter[c-'a']++;

        for (char c : r.toCharArray()){
            if (counter[c-'a'] == 0) 
            return false;
            counter[c-'a']--;
        }
        return true;
    }
}