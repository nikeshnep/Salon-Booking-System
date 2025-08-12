package model;

public class Addbooking {
	private int booking_id;
	private String username;
	private String name;
	private String service;
	private String staff;
	private int service_id;
    private int staff_id;
	private String date;
	private String price;
	private String time;
	private String status;
	public Addbooking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getBid() {
		return booking_id;
	}
	public void setBid(int booking_id) {
		this.booking_id = booking_id;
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getStaff() {
		return staff;
	}
	public void setStaff(String staff) {
		this.staff = staff;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
	
	public Addbooking(int booking_id, String username, String name, String service, String staff, int service_id, int staff_id,  String date, String price, String time, String status) {
		super();
		this.booking_id = booking_id;
		this.username = username;
		this.name = name;
		this.service = service;
		this.staff = staff;
		this.service_id = service_id;
		this.staff_id = staff_id;
		this.date = date;
		this.price = price;
		this.time = time;
		this.status = status;
	}

}
