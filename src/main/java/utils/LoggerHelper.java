package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerHelper {
	
	public static Logger getLog(Class cls) {
		return LogManager.getLogger(cls);
	}
}
