package kz.shift.service.statisticsService;

import kz.shift.model.FullIntegerStatistics;

import java.util.List;


public class IntegerStatisticsService {


    public FullIntegerStatistics calculateIntegerStatistics(List<Integer> elementsList) {
        FullIntegerStatistics integerStatistics = new FullIntegerStatistics();
        integerStatistics.setElementsCount(elementsList.size());
        integerStatistics.setSumOfElements(getSumOfElements(elementsList));
        integerStatistics.setMinValue(getMinValue(elementsList));
        integerStatistics.setMaxValue(getMaxValue(elementsList));
        integerStatistics.setAverageValue(getAverage(elementsList));
        return integerStatistics;
    }


    public int getSumOfElements(List<Integer> elementsList){
        if (elementsList.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (Integer element : elementsList) {
            sum += element;
        }
        return sum;
    }

    public int getMinValue(List<Integer> elementsList)  {
        if (elementsList.isEmpty()) {
            return 0;
        }
        int minValue = elementsList.get(0);
        for (int i = 1; i < elementsList.size(); i++) {
            minValue = Math.min(minValue, elementsList.get(i));
        }
        return minValue;
    }

    public int getMaxValue(List<Integer> elementsList) {
        if (elementsList.isEmpty()) {
            return 0;
        }
        int maxValue = elementsList.get(0);
        for (int i = 1; i < elementsList.size(); i++) {
            maxValue = Math.max(maxValue, elementsList.get(i));
        }
        return maxValue;
    }

    public double getAverage(List<Integer> elementsList) {
        double sum = getSumOfElements(elementsList);
        if (!elementsList.isEmpty()) {
            return sum / elementsList.size();
        }
        return 0;
    }

}



