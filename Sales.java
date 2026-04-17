package Examples;
import java.util.ArrayList;
import java.util.List;

class SalesEmployee {
    protected String employeeName;
    protected String employeeId;

    public SalesEmployee(String employeeName, String employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }
}

class PerformanceEmployee extends SalesEmployee {
    private List<Double> salesEntries;
    private double totalSales;
    private double averageSales;
    private String performanceGrade;

    public PerformanceEmployee(String employeeName, String employeeId) {
        super(employeeName, employeeId);
        this.salesEntries = new ArrayList<Double>();
        this.totalSales = 0.0;
        this.averageSales = 0.0;
        this.performanceGrade = "Not Assigned";
    }

    public void addSales(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Invalid sales amount. Must be greater than zero.");
        } else {
            salesEntries.add(amount);
            System.out.println("Sales entry added.");
        }
    }

    public void calculatePerformance() {
        if (salesEntries.isEmpty()) {
            System.out.println("No sales entries found to calculate.");
            return;
        }

        totalSales = 0;
        for (double sale : salesEntries) {
            totalSales += sale;
        }
        averageSales = totalSales / salesEntries.size();

        if (averageSales >= 20000) {
            performanceGrade = "Excellent";
        } else if (averageSales >= 10000) {
            performanceGrade = "Good";
        } else {
            performanceGrade = "Average";
        }
        System.out.println("Performance Profile Created");
    }

    public void viewSummary() {
        System.out.println("\nPerformance Summary");
        System.out.println("Employee: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Total Sales: " + totalSales);
        System.out.println("Average Sales: " + averageSales);
        System.out.println("Performance Grade: " + performanceGrade);
    }
}