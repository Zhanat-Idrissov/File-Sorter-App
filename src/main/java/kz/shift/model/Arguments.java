package kz.shift.model;

import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Arguments {

    private boolean prefixCheck = false;
    private String outputFilePrefix;

    private boolean pathCheck = false;
    private Path outputFilePath = Paths.get(".");

    private boolean isAppend = false;

    private boolean shortStatisticsCheck = false;
    private boolean fullStatisticsCheck = false;

    private List<File> inputFilesList = new ArrayList<>();

}
