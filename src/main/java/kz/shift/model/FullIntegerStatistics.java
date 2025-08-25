package kz.shift.model;



public class FullIntegerStatistics extends FullNumericStatistics {

    @Override
    public String toString() {
        return "Full statistics of integer elements{" +
                "Sum of elements=" + getSumOfElements() +
                " , Minimum value=" + getMinValue() +
                " , Maximum value=" + getMaxValue() +
                " , Average value=" + getAverageValue() +
                '}';
    }

}
