package kz.shift.service.writingService;

import java.io.File;
import java.util.List;

public interface OutputFileWriteService<T> {

    public void writer(List<T> list, File file, boolean isAppend);
}
