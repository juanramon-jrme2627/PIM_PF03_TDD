package com.pim.jrgs2526;

import java.time.LocalDate;

public class MyDate {
    private int day;
    private Months month;
    private int year;
    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    public MyDate(int day, Months month, int year){
        if(month == null){
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        if(day<1 || day>31){
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        if(!isLeap(year) && month == Months.FEBRUARY && day == 29){
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public MyDate(){
        day = LocalDate.now().getDayOfMonth();
        month = Months.toMonth(LocalDate.now().getMonthValue());
        year = LocalDate.now().getYear();
    }

    public int getDay(){
        return day;
    }
    public Months getMonth(){
        return month;
    }
    public int getYear(){
        return year;
    }
    public void setDay(int day){
        int days = daysInMonth(this.month, this.year);
        if(day > days || day<1){
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        this.day = day;
    }
    public void setMonth(Months month){
        int days = daysInMonth(month, this.year);
        if(this.day > days){
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        this.month = month;
    }
    public void setYear(int year){
        int days = daysInMonth(this.month, year);
        if(!isLeap(year) && this.day > days){
            throw new IllegalArgumentException(ERR_INVALID_YEAR);
        }
        this.year = year;
    }

    private boolean isLeap(int year){
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    private int daysInMonth(Months month, int year){
        switch(month){
            case APRIL, JUNE, SEPTEMBER, NOVEMBER:
                return 30;
            case JANUARY, MARCH, MAY, JULY, AUGUST,OCTOBER, DECEMBER:
                return 31;
            default: //Caso de febrero
                if(isLeap(year)) {
                    return 29;
                } else {
                    return 28;
                }
        }
    }

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }
}
