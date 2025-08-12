package model;

public class Review {
    private int booking_id, service_id, staff_id, id, rating, rid;
    private String comment;
    private String username;
    public Review() {
        // default constructor - can be empty
    }

    public Review(int booking_id, int service_id, int staff_id, int id, int rating,int rid, String comment) {
        this.booking_id = booking_id;
        this.service_id = service_id;
        this.staff_id = staff_id;
        this.id = id;
        this.rating = rating;
        this.rid = rid;
        this.comment = comment;
    }
    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }
    public int getBooking_id() {
        return booking_id;
    }
    public void setService_id(int service_id) {
        this.service_id = service_id;
    }
    public int getService_id() {
        return service_id;
    }
    public void setStaff_id(int Staff_id) {
        this.staff_id = Staff_id;
    }

    public int getStaff_id() {
        return staff_id;
    }

    public int getId() {
        return id;
    }
    public void setId(int Id) {
        this.id = Id;
    }
    public int getRating() {
        return rating;
    }
    public void setRating(int Rating) {
        this.rating = Rating;
    }
    public int getRid() {
        return rid;
    }
    public void setRid(int Rid) {
        this.rid = Rid;
    }

    public String getComment() {
        return comment;
    }
    public void setComment(String Comment) {
        this.comment = Comment;
    }
    

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    // Getters & Setters
}
