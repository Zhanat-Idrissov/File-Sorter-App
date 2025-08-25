package kz.shift;


import kz.shift.model.Arguments;
import kz.shift.service.readingService.InputFileReadService;
import kz.shift.service.parsingService.ArgumentsParserService;
import kz.shift.service.writingService.OutputFileWriteService;
import kz.shift.service.writingService.FloatFileWriteServiceImpl;
import kz.shift.service.writingService.IntegerFileWriteServiceImpl;
import kz.shift.service.writingService.StringFileWriteServiceImpl;
import kz.shift.utils.FilePathUtil;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.util.List;

@Slf4j
public class Main {
    public static void main(String[] args) {

        ArgumentsParserService argumentsParserService = new ArgumentsParserService();
        Arguments arguments = argumentsParserService.parse(args);
        if (arguments == null) {
            log.error("Error: No arguments passed or invalid command passed");
            return;
        }

        InputFileReadService readService = new InputFileReadService();
        readService.read(arguments.getInputFilesList());

        List<String> stringList = readService.getStringList();
        List<Integer> integerList = readService.getIntegerList();
        List<Double> floatList = readService.getFloatList();

        File stringFilePath = FilePathUtil.getStringFilePath(arguments);
        File integerFilePath = FilePathUtil.getIntegerFilePath(arguments);
        File floatFilePath = FilePathUtil.getFloatFilePath(arguments);

        OutputFileWriteService<String> stringWriteService = new StringFileWriteServiceImpl();
        stringWriteService.writer(stringList, stringFilePath, arguments.isAppend());

        OutputFileWriteService<Integer> integerWriteService = new IntegerFileWriteServiceImpl();
        integerWriteService.writer(integerList, integerFilePath, arguments.isAppend());

        OutputFileWriteService<Double> floatWriteService = new FloatFileWriteServiceImpl();
        floatWriteService.writer(floatList, floatFilePath, arguments.isAppend());

        if (arguments.isShortStatisticsCheck()) {
            log.info("Number of integer elements = {}", readService.getIntegerElementsCount());
            log.info("Number of real elements = {}", readService.getFloatElementsCount());
            log.info("Number of string elements = {}", readService.getStringElementsCount());
        } else if (arguments.isFullStatisticsCheck()) {
            log.info(readService.getFullIntegerStatistics().toString());
            log.info(readService.getFullFloatStatistics().toString());
            log.info(readService.getFullStringStatistics().toString());
        }


    }
}