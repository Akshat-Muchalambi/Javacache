package util;

import cache.CacheStatistics;

public class CacheMonitor {

    private CacheStatistics statistics;

    public CacheMonitor(
            CacheStatistics statistics) {

        this.statistics = statistics;
    }

    public void displayStatistics() {

        System.out.println(
                "\n===== CACHE MONITOR =====");

        statistics.printStats();

        System.out.println(
                "=========================");
    }
}