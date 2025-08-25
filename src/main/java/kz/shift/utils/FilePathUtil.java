package kz.shift.utils;

import kz.shift.model.Arguments;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathUtil {

    public static File getStringFilePath(Arguments arguments) {
        String prefix = arguments.isPrefixCheck() ? arguments.getOutputFilePrefix() : "";
        Path path = arguments.isPathCheck() ? arguments.getOutputFilePath() : Paths.get("outputDataFiles");
        return path.resolve(prefix + "strings.txt").toFile();
    }

    public static File getIntegerFilePath(Arguments arguments) {
        String prefix = arguments.isPrefixCheck() ? arguments.getOutputFilePrefix() : "";
        Path path = arguments.isPathCheck() ? arguments.getOutputFilePath() : Paths.get("outputDataFiles");
        return path.resolve(prefix + "integers.txt").toFile();
    }

    public static File getFloatFilePath(Arguments arguments) {
        String prefix = arguments.isPrefixCheck() ? arguments.getOutputFilePrefix() : "";
        Path path = arguments.isPathCheck() ? arguments.getOutputFilePath() : Paths.get("outputDataFiles");
        return path.resolve(prefix + "float.txt").toFile();
    }
}
