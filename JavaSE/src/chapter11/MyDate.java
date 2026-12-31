package chapter11;

public class MyDate {
    private int year;
    private int month;
    private int day;

    public MyDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;

    }

    public String toString() { //오버라이딩
        return String.format("%d년 %d월 %d일", year, month, day);

    }

/*
    public boolean equals(Object o) {
        boolean result = false;
        if (o != null && o instanceof MyDate) {
            MyDate m = (MyDate) o;
            if (this.year == m.year && this.month == m.month && this.day == m.day)
        result = true;
        }
        return result;
    }

*/

}

