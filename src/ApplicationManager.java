import java.io.*;
import java.util.ArrayList;

public class ApplicationManager {

    private ArrayList<ServiceApplication> applications = new ArrayList<>();

    public void addApplication(ServiceApplication app) {
        applications.add(app);
        System.out.println("Application added.");
    }

    public ServiceApplication findApplication(String id) {
        for (ServiceApplication app : applications) {
            if (app.getId().equals(id)) {
                return app;
            }
        }
        return null;
    }

    public void approveApplication(String id) {
        ServiceApplication app = findApplication(id);
        if (app == null) {
            System.out.println("Application not found.");
            return;
        }
        if (app.getStatus().equals("REJECTED")) {
            System.out.println("Cannot approve a rejected application.");
            return;
        }
        app.setStatus("APPROVED");
        System.out.println("Approved successfully.");
    }

    public void rejectApplication(String id) {
        ServiceApplication app = findApplication(id);
        if (app == null) {
            System.out.println("Application not found.");
            return;
        }
        if (app.getStatus().equals("APPROVED")) {
            System.out.println("Cannot reject an approved application.");
            return;
        }
        app.setStatus("REJECTED");
        System.out.println("Rejected successfully.");
    }

    public void displayAll() {
        for (ServiceApplication app : applications) {
            System.out.println(app);
        }
    }

    public double calculateRevenue() {
        double total = 0;
        for (ServiceApplication app : applications) {
            if (app.getStatus().equals("APPROVED")) {
                if (app.getGovernmentService().equals("Birth Certificate")) {
                    total += 20;
                } else if (app.getGovernmentService().equals("Marriage Service")) {
                    total += 40;
                }
            }
        }
        return total;
    }

    public void saveToFile(String filename) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename));
            for (ServiceApplication app : applications) {
                writer.println(app.getId() + "," + app.getCitizen() + "," + app.getGovernmentService() + "," + app.getStatus());
            }
            writer.close();
            System.out.println("Applications saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    ServiceApplication app = new ServiceApplication(data[0], data[1], data[2]);
                    app.setStatus(data[3]);
                    applications.add(app);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public void generateRevenueReport(String filename) {
        double totalRevenue = 0;
        double birthRevenue = 0;
        double marriageRevenue = 0;

        for (ServiceApplication app : applications) {
            if (app.getStatus().equals("APPROVED")) {
                if (app.getGovernmentService().equals("Birth Certificate")) {
                    birthRevenue += 20;
                    totalRevenue += 20;
                } else if (app.getGovernmentService().equals("Marriage Service")) {
                    marriageRevenue += 40;
                    totalRevenue += 40;
                }
            }
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename));
            writer.println(" REVENUE REPORT");
            writer.println("Birth Certificate Revenue: " + birthRevenue);
            writer.println("Marriage Service Revenue: " + marriageRevenue);
            writer.println("Total Revenue: " + totalRevenue);
            writer.close();
            System.out.println("Revenue report generated: " + filename);
        } catch (IOException e) {
            System.out.println("Error writing revenue report: " + e.getMessage());
        }
    }
}
