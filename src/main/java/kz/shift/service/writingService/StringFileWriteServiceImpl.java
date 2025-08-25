package kz.shift.service.writingService;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Slf4j
public class StringFileWriteServiceImpl implements OutputFileWriteService<String> {

    @Override
    public void writer(List<String> list, File file, boolean isAppend) {
        log.info("Start writing to file with data type: \"Strings\" ");

        if (list.isEmpty()) {
            log.warn("ПAn empty list of strings was passed. The file {} will not be created", file.getName());
            return;
        }
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, isAppend))) {
            for (String string : list) {
                bufferedWriter.write(string);
                bufferedWriter.newLine();
            }
        } catch (IOException exception) {
            log.error("An error occurred while writing the file {}: {}", file.getName(), exception.getMessage());
        }

        log.info("Writing to file completed successfully");
    }


}
