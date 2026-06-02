package cache;

public class CacheStatistics {

    private int totalRequests;
    private int cacheHits;
    private int cacheMisses;

    public synchronized void recordHit() {
        totalRequests++;
        cacheHits++;
    }

    public synchronized void recordMiss() {
        totalRequests++;
        cacheMisses++;
    }

    public void printStats() {

        System.out.println("Requests : "
                + totalRequests);

        System.out.println("Hits : "
                + cacheHits);

        System.out.println("Misses : "
                + cacheMisses);

        System.out.println("Hit Ratio : "
                + ((cacheHits * 100.0)
                / totalRequests) + "%");
    }
}