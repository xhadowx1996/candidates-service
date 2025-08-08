package com.example.candidates.dto;

public class ClientMetricsDto {
    private long count;
    private double averageAge;
    private double stdDevAge;

    public ClientMetricsDto() {}
    public ClientMetricsDto(long count, double averageAge, double stdDevAge) {
        this.count = count;
        this.averageAge = averageAge;
        this.stdDevAge = stdDevAge;
    }

    public long getCount() { return count; }
    public void setCount(long count) { this.count = count; }
    public double getAverageAge() { return averageAge; }
    public void setAverageAge(double averageAge) { this.averageAge = averageAge; }
    public double getStdDevAge() { return stdDevAge; }
    public void setStdDevAge(double stdDevAge) { this.stdDevAge = stdDevAge; }
}
