package kz.shift.service.parsingService;

import kz.shift.model.Arguments;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.nio.file.Paths;

@Slf4j
public class ArgumentsParserService {

    public Arguments parse(String[] args) {
        log.info("Start parsing array arguments");
        Arguments arguments = new Arguments();

        for (int i = 0; i < args.length; i++) {
            try {
                if ("-a".equalsIgnoreCase(args[i])) {
                    arguments.setAppend(true);

                } else if ("-p".equalsIgnoreCase(args[i]) && i + 1 < args.length) {
                    arguments.setOutputFilePrefix(args[++i]);
                    arguments.setPrefixCheck(true);

                } else if ("-o".equalsIgnoreCase(args[i]) && i + 1 < args.length) {
                    arguments.setOutputFilePath(Paths.get(args[++i]));
                    arguments.setPathCheck(true);

                } else if ("-f".equalsIgnoreCase(args[i])) {
                    arguments.setShortStatisticsCheck(true);

                } else if ("-s".equalsIgnoreCase(args[i])) {
                    arguments.setFullStatisticsCheck(true);

                } else if (args[i].startsWith("-")) {
                    log.error("Unknown command: {}", args[i]);
                    return null;

                } else {
                    File inputFile = new File(args[i]);
                    if (inputFile.exists() && inputFile.isFile()) {
                        arguments.getInputFilesList().add(inputFile);
                    } else {
                        log.warn("File not found: {}", inputFile.getAbsolutePath());
                    }
                }
            } catch (Exception exception) {
                log.error("Error parsing argument '{}':", args[i]);
                return null;
            }
        }

        if (arguments.getInputFilesList().isEmpty()) {
            log.error("There are no files to process. Please submit the files");
            return null;
        }
        if (arguments.isShortStatisticsCheck() && arguments.isFullStatisticsCheck()) {
            log.error("Error using -f and -s commands together");
            return null;
        }

        log.info("Arguments parsing completed successfully");
        return arguments;
    }


}

