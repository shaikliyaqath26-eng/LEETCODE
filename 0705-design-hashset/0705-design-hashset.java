class MyHashSet {
    int[] arr;
    public MyHashSet() {
        arr=new int[1000001];//intially we put all elements 0
    }
    
    public void add(int key) {
        arr[key]=1; //for inserting we put 1 means present in that index...
    }
    
    public void remove(int key) {
        arr[key]=0;/*for remove 0 using boolean also we can do like assuming all initial as false and then we do true or false*/
    }
    
    public boolean contains(int key) {
        return arr[key]==1;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */