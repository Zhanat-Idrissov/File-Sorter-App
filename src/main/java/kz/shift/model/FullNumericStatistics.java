package kz.shift.model;

import lombok.*;

@Getter
@Setter
@ToString
public abstract class FullNumericStatistics {
    private int elementsCount;
    private double sumOfElements;
    private double minValue;
    private double maxValue;
    private double averageValue;
}
