package practice;

import generic_utility.javautility;

public class javautility_practice {

	public static void main(String[] args) {
		javautility jutil = new javautility();
		 String date = jutil.getCalendarDetails("dd-mm-yy");
		 String date2 = jutil.getCalendarDetails("dd-mmm-yyy");
		 int Date1=jutil.getRandomNumbers(1000);
		 
		
		System.out.println(date);
		System.out.println(Date1);
		System.out.println(date2);
	

	}

}
