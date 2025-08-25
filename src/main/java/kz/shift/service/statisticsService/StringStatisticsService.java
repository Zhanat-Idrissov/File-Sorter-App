package kz.shift.service.statisticsService;


import kz.shift.model.FullStringStatistics;

import java.util.List;

public class StringStatisticsService {


    public FullStringStatistics calculateStringStatistics(List<String> elementsList) {
        FullStringStatistics stringStatistics = new FullStringStatistics();
        stringStatistics.setCount(elementsList.size());
        stringStatistics.setMinLength(getMinLength(elementsList));
        stringStatistics.setMaxLength(getMaxLength(elementsList));
        return stringStatistics;
    }


    public int getMinLength(List<String> elementsList) {
        if (elementsList.isEmpty()) {
            return 0;
        }
        int minLength = elementsList.get(0).length();
        for (int i = 1; i < elementsList.size(); i++) {
            minLength = Math.min(minLength, elementsList.get(i).length());
        }
        return minLength;
    }

    public int getMaxLength(List<String> elementsList) {
        if (elementsList.isEmpty()) {
            return 0;
        }
        int maxLength = elementsList.get(0).length();
        for (int i = 1; i < elementsList.size(); i++) {
            maxLength = Math.max(maxLength, elementsList.get(i).length());
        }
        return maxLength;
    }


}
