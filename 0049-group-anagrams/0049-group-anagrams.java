// sort the strings

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<Element> list = new ArrayList<>();

        for(int i=0;i<strs.length;i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String s = new String(arr);
            list.add(new Element(s,i));
        }

        HashMap<String, List<String>> map = new HashMap<>();
        for(Element e : list){
            if(!map.containsKey(e.str))map.put(e.str, new ArrayList<>());
            map.get(e.str).add(strs[e.idx]);
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> l : map.values()){
            result.add(l);
        }

        return result;
    }
}
class Element{
    String str;
    int idx;

    Element(String str, int idx){
        this.str = str;
        this.idx = idx;
    }
}