package com.login360.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import com.login360.exception.CustomRuntimeException;
import lombok.experimental.UtilityClass;

@UtilityClass
public class DateUtil {
	public static String currentDate() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
		final LocalDateTime now = LocalDateTime.now();
		return dtf.format(now);
	}

	public static String currentYear() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yy");
		final LocalDateTime now = LocalDateTime.now();
		return dtf.format(now);
	}

	public static String previuos7thDate() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
		final LocalDate now = LocalDate.now();
		final LocalDate sevenDaysAgo = now.minusDays(7);
		return dtf.format(sevenDaysAgo);
	}

	public static String previuos30thDate() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
		final LocalDate now = LocalDate.now();
		final LocalDate thirtyDaysAgo = now.minusDays(31);
		return dtf.format(thirtyDaysAgo);
	}

	public static Date[] previuos3MonthDate() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
		final LocalDate now = LocalDate.now();
		final LocalDate threeMonthAgo = now.minusMonths(3);
		final LocalDate startDate = LocalDate.of(threeMonthAgo.getYear(), threeMonthAgo.getMonth(), 1);
		final LocalDate endDate = LocalDate.now().plusDays(1);
		return new Date[] { DateUtil.converStringToDate(dtf.format(startDate)),
				DateUtil.converStringToDate(dtf.format(endDate)) };
	}

	public static String previuos365thDate() {
		final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
		final LocalDate now = LocalDate.now();
		final LocalDate three65DaysAgo = now.minusDays(365);
		return dtf.format(three65DaysAgo);
	}

	public static Date converStringToDate(String date) {
		if (date != null && date.contains("Sept")) {
	        date = date.replace("Sept", "Sep");
	    }
		System.out.println("date:" + date);
		final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MMM-dd", Locale.ENGLISH);
		try {
			return formatter.parse(date);
		} catch (ParseException e) {
			throw new CustomRuntimeException("Invalid:" + date);
		}
	}

	public static String formatStringDate(String date) {
		if (date != null && date.contains("Sept")) {
	        date = date.replace("Sept", "Sep");
	    }
		final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MMM-dd", Locale.ENGLISH);
		try {
			final Date fDate = formatter.parse(date);
			return new SimpleDateFormat("yyyy-MMM-dd").format(fDate);
		} catch (ParseException e) {
			throw new CustomRuntimeException("Invalid:" + date);
		}
	}

	public static String formatStringDate(Date date) {
		return new SimpleDateFormat("yyyy-MMM-dd HH:mm").format(date);
	}
	
	public static String formatStringDate(String date, String inputPattern, String outputPattern) {
	    try {
	        SimpleDateFormat inputFormatter = new SimpleDateFormat(inputPattern, Locale.ENGLISH);
	        Date parsedDate = inputFormatter.parse(date);

	        SimpleDateFormat outputFormatter = new SimpleDateFormat(outputPattern, Locale.ENGLISH);
	        return outputFormatter.format(parsedDate);

	    } catch (ParseException e) {
	        throw new CustomRuntimeException("Invalid date: " + date + " with inputPattern: " + inputPattern);
	    }
	}



	public static List<LocalDate> getDatesBetween(LocalDate startDate, LocalDate endDate) {
		final List<LocalDate> dates = new ArrayList<>();
		LocalDate currentDate = startDate;
		while (!currentDate.isAfter(endDate)) {
			dates.add(currentDate);
			currentDate = currentDate.plusDays(1);
		}
		return dates;
	}

	public static String nextMonthAndYear() {
		final LocalDate today = LocalDate.now();
		final LocalDate nextMonth = today.plusMonths(1);
		final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MMM");
		return nextMonth.format(formatter);
	}

	public static String currentMonth() {
		final LocalDate today = LocalDate.now();
		final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MMM");
		return today.format(formatter);
	}
}