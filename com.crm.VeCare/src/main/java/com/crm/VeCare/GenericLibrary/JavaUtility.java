package com.crm.VeCare.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
/**
 * 
 */
public class JavaUtility {
	
	/**
	 * 
	 * @param i 
	 * @return
	 */
	public int generateRandom(int i) {
		Random r=new Random();
		int value = r.nextInt(50);
		return value;
	}
	/**
	 * 
	 * @param pattern
	 * @return
	 */
	public String getDateAndTime(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;
	}

}
