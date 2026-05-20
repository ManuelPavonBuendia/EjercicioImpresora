package com.example.dam.gs.psp.utils.logs;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogsUtils {

    private static final String FICHERO_LOG = "fichero.log";
    private static final String LOGGER_NAME = "MiLog";

    public static Logger getLogger() {
        Logger logger = Logger.getLogger(LOGGER_NAME);

        try {
            FileHandler fh = new FileHandler(FICHERO_LOG, true);
            SimpleFormatter formato = new SimpleFormatter();

            fh.setFormatter(formato);
            logger.addHandler(fh);
        } catch (IOException e) {
            LogsUtils.getLogger().warning(e.getMessage());
        }
        return logger;
    }
}
