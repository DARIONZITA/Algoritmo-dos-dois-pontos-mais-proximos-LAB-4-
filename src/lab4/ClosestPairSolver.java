/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author DELL
 */
class ClosestPairSolver {
    
    private long comparisons;
    private long executionTimeNs;
    private long memoryUsedBytes;

    public ClosestPairResult solve(List<Point> pontos) {
        long start = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();

        if (pontos == null || pontos.size() < 2) {
            throw new IllegalArgumentException("É necessário pelo menos 2 pontos.");
        }

        Point[] pointsByX = pontos.toArray(new Point[0]);
        Arrays.sort(pointsByX, Comparator
            .comparingDouble(Point::getX)
            .thenComparingDouble(Point::getY));

        Result internal = closestPair(pointsByX, 0, pointsByX.length);

        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        this.memoryUsedBytes = Math.max(0, memoryAfter - memoryBefore);
        this.executionTimeNs = System.nanoTime() - start;

        double distance = Math.sqrt(internal.minDistSq);

        return new ClosestPairResult(
            internal.pointA,
            internal.pointB,
            distance,
            internal.comparisons,
            this.executionTimeNs,
            this.memoryUsedBytes
        );
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public long getMemoryUsedBytes() {
        return memoryUsedBytes;
    }

    private Result closestPair(Point[] pointsByX, int lo, int hi) {
        int n = hi - lo;
        if (n <= 3) {
            return bruteForce(pointsByX, lo, hi);
        }

        int mid = lo + (n / 2);
        double midX = pointsByX[mid].getX();

        Result left = closestPair(pointsByX, lo, mid);
        Result right = closestPair(pointsByX, mid, hi);

        long combinedComparisons = left.comparisons + right.comparisons;
        Result best = left.minDistSq <= right.minDistSq ? left : right;
        double d = best.minDistSq;

        Point[] mergedByY = mergeByY(left.pointsByY, right.pointsByY);

        Point[] strip = new Point[n];
        int stripSize = 0;
        for (Point p : mergedByY) {
            double dx = p.getX() - midX;
            if (dx * dx < d) {
                strip[stripSize++] = p;
            }
        }

        for (int i = 0; i < stripSize; i++) {
            Point p = strip[i];
            for (int j = i + 1; j < stripSize; j++) {
                Point q = strip[j];
                double dy = q.getY() - p.getY();
                if (dy * dy >= d) {
                    break;
                }
                double distSq = p.distanceSquared(q);
                combinedComparisons++;
                if (distSq < d) {
                    d = distSq;
                    best = new Result(p, q, d, mergedByY, combinedComparisons);
                }
            }
        }

        return new Result(best.pointA, best.pointB, d, mergedByY, combinedComparisons);
    }

    private Result bruteForce(Point[] pointsByX, int lo, int hi) {
        double minDistSq = Double.POSITIVE_INFINITY;
        Point bestA = null;
        Point bestB = null;
        long localComparisons = 0;

        for (int i = lo; i < hi; i++) {
            for (int j = i + 1; j < hi; j++) {
                double distSq = pointsByX[i].distanceSquared(pointsByX[j]);
                localComparisons++;
                if (distSq < minDistSq) {
                    minDistSq = distSq;
                    bestA = pointsByX[i];
                    bestB = pointsByX[j];
                }
            }
        }

        Point[] byY = Arrays.copyOfRange(pointsByX, lo, hi);
        Arrays.sort(byY, Comparator.comparingDouble(Point::getY));
        return new Result(bestA, bestB, minDistSq, byY, localComparisons);
    }

    private Point[] mergeByY(Point[] left, Point[] right) {
        Point[] merged = new Point[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i].getY() <= right[j].getY()) {
                merged[k++] = left[i++];
            } else {
                merged[k++] = right[j++];
            }
        }
        while (i < left.length) {
            merged[k++] = left[i++];
        }
        while (j < right.length) {
            merged[k++] = right[j++];
        }

        return merged;
    }

    private static class Result {
        private final Point pointA;
        private final Point pointB;
        private final double minDistSq;
        private final Point[] pointsByY;
        private long comparisons;

        private Result(Point pointA, Point pointB, double minDistSq, Point[] pointsByY, long comparisons) {
            this.pointA = pointA;
            this.pointB = pointB;
            this.minDistSq = minDistSq;
            this.pointsByY = pointsByY;
            this.comparisons = comparisons;
        }
    }
}
