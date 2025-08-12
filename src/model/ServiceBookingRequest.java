package model;
public class ServiceBookingRequest {
    public int serviceId;
    public String serviceName;
    public int staffId;
    public String staffName;
    public double price;

    public ServiceBookingRequest(int serviceId, String serviceName, int staffId, String staffName, double price ) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.staffId = staffId;
        this.staffName = staffName;
        this.price = price;
    }
    public int getServiceId() {
        return serviceId;
    }

    // ✅ Optional: Also add these for completeness
    public String getServiceName() {
        return serviceName;
    }

    public int getStaffId() {
        return staffId;
    }
    public String getStaffName() {
        return serviceName;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return "ServiceBookingRequest{" +
               "serviceId=" + serviceId +
               ", serviceName='" + serviceName + '\'' +
               ", staffId=" + staffId +
               ", staffName='" + staffName + '\'' +
               '}';
    }
}
