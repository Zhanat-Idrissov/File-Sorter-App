package kz.shift.service.statisticsService;

import kz.shift.model.FullFloatStatistics;
import kz.shift.model.FullIntegerStatistics;
import kz.shift.model.FullStringStatistics;
import lombok.Getter;

import java.util.List;
@Getter
public class StatisticsManagerService {

    public int getElementsCount(List<?> elementsList) {
        return  elementsList.size();
    }

    public FullIntegerStatistics getFullIntegerStatistics(List<Integer> elementsList) {
        IntegerStatisticsService service = new IntegerStatisticsService();
        return service.calculateIntegerStatistics(elementsList);
    }

    public FullFloatStatistics getFullFloatStatistics(List<Double> elementsList) {
        FloatStatisticsService service = new FloatStatisticsService();
        return service.calculateFloatStatistics(elementsList);
    }

    public FullStringStatistics getFullStringStatistics(List<String> elementsList) {
        StringStatisticsService service = new StringStatisticsService();
        return service.calculateStringStatistics(elementsList);
    }









}
