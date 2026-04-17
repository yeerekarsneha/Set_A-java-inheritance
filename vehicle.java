package Examples;

public class vehicle {
	private String OwnerName;
	private String vehicleNumber;
	private String vehicleType;
	public vehicle(String ownerName, String vehicleNumber, String vehicleType) {
		super();
		this.OwnerName = ownerName;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
	}
	 void displayVehicleDetails() {
	        System.out.println("--- Vehicle Details ---");
	        System.out.println("Owner Name: " + OwnerName);
	        System.out.println("Vehicle Number: " + vehicleNumber);
	        System.out.println("Vehicle Type: " + vehicleType);
	    }
	
	

}
class ServiceVehicle  extends vehicle{
	private String ServiceCenterName;
	private String ServiceCategory;
	public ServiceVehicle(String ownerName, String vehicleNumber, String vehicleType, String serviceCenterName,
			String serviceCategory) {
		super(ownerName, vehicleNumber, vehicleType);
		ServiceCenterName = serviceCenterName;
		ServiceCategory = serviceCategory;
		System.out.println("vehicle profile has been created.");
	}
	 void updateServiceCategory(String category) {
	        if (category == null && category.equals("")) {
	            System.out.println("Invalid input! Cannot update.");
	        } else {
	            this.ServiceCategory = category;
	            System.out.println("Service category updated successfully.");
	        }
	    }

	    void updateServiceCenter(String center) {
	        if (center == null && center.equals("")) {
	            System.out.println("Invalid input! Cannot update.");
	        } else {
	            this.ServiceCenterName = center;
	            System.out.println("Service center updated successfully.");
	        }
	    }
	    

	    void displayFullProfile() {
	        displayVehicleDetails();
	        System.out.println("Service Center: " + ServiceCenterName);
	        System.out.println("Service Category: " + ServiceCategory);
	    }
		
	}
