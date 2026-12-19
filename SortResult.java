/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package belajar.coding.employee;

/**
 *
 * @author DeLL
 */
public class SortResult {
    private final String algorithmName;
    private final int dataSize;
    private final double executionTimeMs;
    private final long comparisons;

    public SortResult(String algorithmName, int dataSize, double executionTimeMs, long comparisons) {
        this.algorithmName = algorithmName;
        this.dataSize = dataSize;
        this.executionTimeMs = executionTimeMs;
        this.comparisons = comparisons;
    }

    public String getAlgorithmName() { return algorithmName; }
    public int getDataSize() { return dataSize; }
    public double getExecutionTimeMs() { return executionTimeMs; }
    public long getComparisons() { return comparisons; }
}
