package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class BookingSuggestion {
    private Staff staff;
    private LocalDate date;
    private LocalTime time;

    public BookingSuggestion(Staff staff, LocalDate date, LocalTime time) {
        this.staff = staff;
        this.date = date;
        this.time = time;
    }

    // Getter and Setter for staff
    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    // Getter and Setter for date
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Getter and Setter for time
    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "BookingSuggestion{" +
               "staff=" + staff +
               ", date=" + date +
               ", time=" + time +
               '}';
    }
}
