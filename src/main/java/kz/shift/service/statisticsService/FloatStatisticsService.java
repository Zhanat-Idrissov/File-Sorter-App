package kz.shift.service.statisticsService;


import kz.shift.model.FullFloatStatistics;

import java.util.List;

public class FloatStatisticsService {

    public FullFloatStatistics calculateFloatStatistics(List<Double> elementsList) {
        FullFloatStatistics floatStatistics = new FullFloatStatistics();
        floatStatistics.setElementsCount(elementsList.size());
        floatStatistics.setSumOfElements(getSumOfElements(elementsList));
        floatStatistics.setMinValue(getMinValue(elementsList));
        floatStatistics.setMaxValue(getMaxValue(elementsList));
        floatStatistics.setAverageValue(getAverage(elementsList));
        return floatStatistics;
    }


    public double getSumOfElements(List<Double> elementsList){
        if (elementsList.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Double element : elementsList) {
            sum += element;
        }
        return sum;
    }

    public double getMinValue(List<Double> elementsList)  {
        if (elementsList.isEmpty()) {
            return 0;
        }
        double minValue = elementsList.get(0);
        for (int i = 1; i < elementsList.size(); i++) {
            minValue = Math.min(minValue, elementsList.get(i));
        }
        return minValue;
    }

    public double getMaxValue(List<Double> elementsList) {
        if (elementsList.isEmpty()) {
            return 0;
        }
        double maxValue = elementsList.get(0);
        for (int i = 1; i < elementsList.size(); i++) {
            maxValue = Math.max(maxValue, elementsList.get(i));
        }
        return maxValue;
    }

    public double getAverage(List<Double> elementsList) {
        double sum = getSumOfElements(elementsList);
        if (!elementsList.isEmpty()) {
            return sum / elementsList.size();
        }
        return 0;
    }
}
