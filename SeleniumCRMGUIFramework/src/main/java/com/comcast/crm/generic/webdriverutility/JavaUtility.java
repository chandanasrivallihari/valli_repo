package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
		Random random = new Random();
		int ranDomNumber = random.nextInt(5000);

		return ranDomNumber;

	}
	public String getSystemDateYYDDMM() {

		Date dateObj = new Date();
		
		SimpleDateFormat sim  = new SimpleDateFormat("yyyy-MM-dd");
		String date = sim.format(dateObj);
		return date;
		
	}
	public String getReqDateYYYYMMDD(int days){
		Date dateObj=new Date();
	    SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	    Calendar cal = Calendar.getInstance();
	    cal.add(Calendar.DAY_OF_MONTH,days);
	    String  reqDate= sdf.format(cal.getTime());
	    return reqDate;		
	}
}
