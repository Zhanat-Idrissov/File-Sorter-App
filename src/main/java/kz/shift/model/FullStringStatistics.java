package kz.shift.model;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class FullStringStatistics {

    private int count;
    private int minLength;
    private int maxLength;



    @Override
    public String toString() {
        return "Full statistics of string elements{" +
                "Count=" + count +
                " , Minimum string length=" + minLength +
                " , Maximum string length=" + maxLength +
                '}';
    }
}
