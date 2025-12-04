package com.Logs;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogsPractice {
	private static Logger demologger= LogManager.getLogger(LogsPractice.class);

	public static void main(String[] args) {
		
		demologger.error("Click Successfull");
		demologger.info("Click Successfull");
		demologger.fatal("Click Successfull");
		demologger.debug("Click Successfull");
		

	}

}
