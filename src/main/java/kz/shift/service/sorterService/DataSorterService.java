package kz.shift.service.sorterService;

import lombok.extern.slf4j.Slf4j;


public class DataSorterService {

    public boolean isInteger(String line) {

        try{
            Integer.parseInt(line);
            return true;
        } catch(NumberFormatException exception) {
            return false;
        }

    }

    public boolean isFloat(String line)  {
        try{
            if (isInteger(line)) {
                return false;
            }
            Double.parseDouble(line);
            return true;
        } catch(NumberFormatException exception) {
            return false;
        }
    }

}
