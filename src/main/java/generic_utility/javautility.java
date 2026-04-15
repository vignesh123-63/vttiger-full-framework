package generic_utility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class javautility {

	/**
	 * This method is used to give the calendar details
	 * @param pattern
	 * @return
	 */
	public String getCalendarDetails(String pattern) {
		Calendar cal =Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;
		
	}
	/**
	 * This method is used to generate random numbers
	 * @return 
	 */
	public int getRandomNumbers(int bound) {
		Random r = new Random();
		int num = r.nextInt(bound);
		return num;
			
	}
}
