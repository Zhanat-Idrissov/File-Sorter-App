package kz.shift.service.readingService;

import kz.shift.model.FullFloatStatistics;
import kz.shift.model.FullIntegerStatistics;
import kz.shift.model.FullStringStatistics;
import kz.shift.service.sorterService.DataSorterService;
import kz.shift.service.statisticsService.StatisticsManagerService;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Getter
@Slf4j
public class InputFileReadService {

    private final DataSorterService dataSorterService = new DataSorterService();
    private final StatisticsManagerService statisticsManager = new StatisticsManagerService();

    private final List<String> stringList = new ArrayList<>();
    private final List<Integer> integerList = new ArrayList<>();
    private final List<Double> floatList = new ArrayList<>();

    private FullIntegerStatistics fullIntegerStatistics;
    private FullFloatStatistics fullFloatStatistics;
    private FullStringStatistics fullStringStatistics;
    private int integerElementsCount;
    private int floatElementsCount;
    private int stringElementsCount;


    public void read(List<File> files) {
        log.info("Start reading files for processing. Files received: {}", files.size());

        if (files.isEmpty()) {
            log.warn("The list of files to read is empty");
            return;
        }

        for (File file : files) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();

                    if (dataSorterService.isInteger(line)) {
                        integerList.add(Integer.parseInt(line));

                    } else if (dataSorterService.isFloat(line)) {
                        floatList.add(Double.parseDouble(line));

                    } else {
                        stringList.add(line);
                    }
                }
            } catch (IOException exception) {
                log.error("File read error {}: {}", file.getName(), exception.getMessage());
            }
        }
        log.info("Reading all files completed successfully");

        log.info("Starting the process of creating full statistics of the received elements");
        fullIntegerStatistics = statisticsManager.getFullIntegerStatistics(integerList);
        fullFloatStatistics = statisticsManager.getFullFloatStatistics(floatList);
        fullStringStatistics = statisticsManager.getFullStringStatistics(stringList);
        log.info("The process of creating full file statistics has been completed successfully");

        log.info("Starting the process of creating short statistics of the received elements");
        integerElementsCount = integerList.size();
        floatElementsCount = floatList.size();
        stringElementsCount = stringList.size();
        log.info("The process of creating a short file statistics has been completed successfully");

    }






}
