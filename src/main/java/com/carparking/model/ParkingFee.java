package com.carparking.model;

import java.math.BigDecimal;
import java.util.Objects;
import com.carparking.enums.SpotType;
public final class ParkingFee {
    private final BigDecimal baseRate;
    private final BigDecimal hourlyRate;

    private ParkingFee(BigDecimal baseRate, BigDecimal hourlyRate) {
        this.baseRate = baseRate;
        this.hourlyRate = hourlyRate;
    }

    public static ParkingFee of(BigDecimal baseRate, BigDecimal hourlyRate) {
        Objects.requireNonNull(baseRate, "Base rate cannot be null");
        Objects.requireNonNull(hourlyRate, "Hourly rate cannot be null");
        if (baseRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Base rate cannot be negative");
        }
        if (hourlyRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative");
        }
        return new ParkingFee(baseRate, hourlyRate);
    }

    public static ParkingFee standard() {
        return new ParkingFee(new BigDecimal("2.00"), new BigDecimal("1.50"));
    }

    public BigDecimal getBaseRate() {
        return baseRate;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public BigDecimal calculateFee(long durationInMinutes) {
        var hours = BigDecimal.valueOf(durationInMinutes).divide(BigDecimal.valueOf(60));
        return baseRate.add(hourlyRate.multiply(hours));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ParkingFee that = (ParkingFee) o;
        return baseRate.compareTo(that.baseRate) == 0 &&
               hourlyRate.compareTo(that.hourlyRate) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseRate, hourlyRate);
    }

    @Override
    public String toString() {
        return "ParkingFee{baseRate=" + baseRate + ", hourlyRate=" + hourlyRate + "/hour}";
    }
}
