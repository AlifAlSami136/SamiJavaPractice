package DateAndTime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateAndTime {

    static void main(String[] args) {
// How to work with Date and Times using JAVA
        //(LocalDate, LocalTime,LocalDateTime,UTC timestamp)
        LocalDate date = LocalDate.now();

        System.out.println(date);


        LocalTime time = LocalTime.now();
        System.out.println(time);


        //****Custom Format****
//
//        Symbol	Meaning	Presentation	Examples
//        G	era	text	AD; Anno Domini; A
//        u	year	year	2004; 04
//        y	year-of-era	year	2004; 04
//        D	day-of-year	number	189
//        M/L	month-of-year	number/text	7; 07; Jul; July; J
//        d	day-of-month	number	10
//        Q/q	quarter-of-year	number/text	3; 03; Q3; 3rd quarter
//        Y	week-based-year	year	1996; 96
//        w	week-of-week-based-year	number	27
//        W	week-of-month	number	4
//        E	day-of-week	text	Tue; Tuesday; T
//        e/c	localized day-of-week	number/text	2; 02; Tue; Tuesday; T
//        F	week-of-month	number	3
//        a	am-pm-of-day	text	PM
//        h	clock-hour-of-am-pm (1-12)	number	12
//        K	hour-of-am-pm (0-11)	number	0
//        k	clock-hour-of-am-pm (1-24)	number	0
//        H	hour-of-day (0-23)	number	0
//        m	minute-of-hour	number	30
//        s	second-of-minute	number	55
//        S	fraction-of-second	fraction	978
//        A	milli-of-day	number	1234
//        n	nano-of-second	number	987654321
//        N	nano-of-day	number	1234000000
        //EXTRACTED FROM OFFICIAL JAVA DOCUMENTATION.

        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM_yyyy HH:mm:ss");

        String newDateTime = dateTime.format(formatter);
        System.out.println(newDateTime);


        //***Custom DateTime Object***


        LocalDateTime dateTime1 = LocalDateTime.of(2026, 1, 1, 12, 25, 25);
        LocalDateTime dateTime2 = LocalDateTime.of(2025, 1, 1, 12, 25, 25);


        if (dateTime1.isAfter(dateTime2)) {
            System.out.println(dateTime1 + "Is after " + dateTime2);
        } else if (dateTime2.isAfter(dateTime1)) {
            System.out.println(dateTime1 + "Is Before " + dateTime2);
        } else if (dateTime1.equals(dateTime2)) {
            System.out.println(dateTime1 + "Is equals " + dateTime2);
        } else {
            System.out.println("SOMETHING IS WRONG !!!");
        }
    }


}
