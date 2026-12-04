package InMemoryCache;

import java.util.HashMap;
import java.util.Map;

public class InMemoryCache <K,V>{
    static class CacheEntry<V>{
        V value;
        long expiryTime;
        public CacheEntry(V value,long expiryTime){
            this.value = value;
            this.expiryTime = expiryTime;
        }
    }

    private final Map<K,CacheEntry<V>>hm = new HashMap<>();

    public synchronized void put(K key, V value, long ttlInMillis){
        if(ttlInMillis<=0) {
            //remove key
            remove(key);
            return;
        }

        long ttl = System.currentTimeMillis() + ttlInMillis;
        hm.put(key,new CacheEntry<>(value,ttl));
    }

    public synchronized void remove(K key){
        hm.remove(key);
    }

    public synchronized V get(K key){
        CacheEntry<V>entry = hm.get(key);
        if(entry==null) {
            return null;
        }

        if(entry.expiryTime <= System.currentTimeMillis()) {//expired
            remove(key);
            return null;
        }
        return entry.value;
    }

    public synchronized boolean containsKey(K key){
        return get(key) != null;
    }

    public synchronized void clear(){
        hm.clear();
    }

    public synchronized int size(){
        long currentTime = System.currentTimeMillis();

        hm.entrySet().removeIf(
                entry-> entry.getValue().expiryTime >= currentTime
        );
        return hm.size();
    }

    public static void main(String[] args) throws InterruptedException {
        InMemoryCache<String,String>inMemoryCache = new InMemoryCache<String, String>();
        inMemoryCache.put("user1","xyz",30000);
        inMemoryCache.put("user2","pqr",50000);
        inMemoryCache.put("user3","abc",10000);
        inMemoryCache.put("user4","jkl",30000);

        System.out.println(inMemoryCache.get("user1"));
        System.out.println(inMemoryCache.get("user3"));
        System.out.println(inMemoryCache.get("user4"));

        Thread.sleep(10000);

        System.out.println(inMemoryCache.get("user1"));
        System.out.println(inMemoryCache.get("user3"));
        System.out.println(inMemoryCache.get("user4"));

    }
}
