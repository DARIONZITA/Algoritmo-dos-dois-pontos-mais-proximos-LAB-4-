/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4;

/**
 *
 * @author DELL
 */
class ClosestPairResult {
    private final Point pointA;
    private final Point pointB;
    private final double distance;
    private final long comparisons;
    private final long executionTimeNs;
    private final long memoryUsedBytes;

    public ClosestPairResult(Point pointA, Point pointB, double distance,
                             long comparisons, long executionTimeNs, long memoryUsedBytes) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.distance = distance;
        this.comparisons = comparisons;
        this.executionTimeNs = executionTimeNs;
        this.memoryUsedBytes = memoryUsedBytes;
    }

    public Point getPointA() {
        return pointA;
    }

    public Point getPointB() {
        return pointB;
    }

    public double getDistance() {
        return distance;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public double getExecutionTimeMs() {
        return executionTimeNs / 1_000_000.0;
    }

    public long getMemoryUsedBytes() {
        return memoryUsedBytes;
    }

    public double getMemoryUsedMB() {
        return memoryUsedBytes / (1024.0 * 1024.0);
    }
}
