// HashSet -> returns boolean on insert and delete O(1)
//            but get() won't work

// HashMap -> insert, delete O(1)
// maintain keys in arraylist -> del (list.remove()) but it is O(n)
//                               O(1) -> swap idx with last idx and remove last idx
//                               track the element index inside the same hashmap

// return random using Random class's nextInt(n) 


class RandomizedSet {

    HashMap<Integer,Integer> map;
    List<Integer> keys;

    public RandomizedSet() {
        map = new HashMap<>();
        keys = new ArrayList<>();
    }
    
    public boolean insert(int val) {
        boolean result = false;
        if(!map.containsKey(val)){
            result = true;
            keys.add(val); // add key in list
            map.put(val, keys.size()-1); // track the idx
        }
        return result;
    }
    
    public boolean remove(int val) {
        boolean result = false;
        if(map.containsKey(val)){
            result = true;
            // swap
            int temp = keys.get(keys.size()-1);
            keys.set(keys.size()-1, val);
            keys.set(map.get(val), temp);
            // remove last idx
            keys.remove(keys.size()-1);
            // update hashmap index mapping
            map.put(temp, map.get(val));
            map.remove(val);
        }
        return result;
    }
    
    public int getRandom() {
        Random random = new Random();
        return keys.get(random.nextInt(keys.size()));
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */