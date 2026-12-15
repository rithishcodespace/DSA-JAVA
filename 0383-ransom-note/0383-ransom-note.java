class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> r_map = new HashMap<>();
        HashMap<Character,Integer> m_map = new HashMap<>();

        for(int i=0;i<ransomNote.length();i++){
            r_map.put(ransomNote.charAt(i), r_map.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            m_map.put(magazine.charAt(i), m_map.getOrDefault(magazine.charAt(i),0)+1);
        }

        for(char key : r_map.keySet()){
            if(!m_map.containsKey(key)) return false;
            if(r_map.get(key) > m_map.get(key))return false;
        }

        return true;
    }
}