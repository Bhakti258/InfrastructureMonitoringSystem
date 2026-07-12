import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Server> servers = new ArrayList<>();
        boolean running = true;
        
        while(running){
            System.out.println("\n=========================================");
            System.out.println("    Infrastructure Monitoring System");
            System.out.println("=========================================");

            System.out.println("1. Add Server");
            System.out.println("2. Monitor All Servers");
            System.out.println("3. View All Servers");
            System.out.println("4. Search Server");
            System.out.println("5. Remove Server");
            System.out.println("6. Dashboard");
            System.out.println("7. Generate Report");
            System.out.println("8. Exit");

            System.out.print("Enter your choice : ");  

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Server Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter IP Address : ");
                    String ip = sc.nextLine();

                    Server server = new Server(name, ip);

                    servers.add(server);

                    System.out.println("\nServer Added Successfully!");
                    break;
                
                 case 2:
                    if(servers.isEmpty()){
                        System.out.println("\nNo Servers Available.");
                    }else{
                        System.out.println("\n========= Monitoring Servers =========");
                        for(Server s : servers){
                            s.updateUsage();
                            s.displayInfo();
                            s.checkHealth();
                            System.out.println();
                        }
                    }
                    break;
                
                case 3:
                    if(servers.isEmpty()){
                        System.out.println("\nNo Servers Available.");
                    }else{
                        for(Server s : servers){
                            s.displayInfo();
                        }
                    }
                    break;
               
                case 4:
                    if(servers.isEmpty()){
                        System.out.println("\nNo Servers Available.");
                    }else{
                        sc.nextLine();

                        System.out.print("Enter Server Name to Search: ");
                        String searchName = sc.nextLine();

                        boolean found = false;

                        for(Server s : servers){
                            if(s.serverName.equalsIgnoreCase(searchName)){
                                System.out.println("\nServer Found!");
                                s.displayInfo();

                                found = true;
                                break;
                            }
                        }
                        if(!found){
                            System.out.println("\nServer Not Found.");
                        }
                    }
                    break;
                case 5:
                    if(servers.isEmpty()){
                        System.out.println("\nNo Servers Available.");
                    }else{
                        sc.nextLine();
                        System.out.print("Enter Server Name to Remove : ");
                        String removeName = sc.nextLine();

                        boolean removed = false;

                        for(int i = 0; i < servers.size(); i++){
                            if(servers.get(i).serverName.equalsIgnoreCase(removeName)){
                                servers.remove(i);
                                System.out.println("\nServer Removed Successfully!");
                                removed = true;
                                break;
                            }
                        }
                        if(!removed){
                            System.out.println("\nServer Not Found.");
                        }
                    }
                    break;
                case 6:
                    if(servers.isEmpty()){
                        System.out.println("\nNo Servers Available.");
                    }else{
                        int totalCPU = 0;
                        int totalMemory = 0;
                        int totalDisk = 0;
                        int upServers = 0;
                        int downServers = 0;
                        int healthy = 0;
                        int warning = 0;
                        int critical = 0;

                        for(Server s : servers){

                            totalCPU += s.cpuUsage;
                            totalMemory += s.memoryUsage;
                            totalDisk += s.diskUsage;

                            if(s.status){
                                upServers++;
                            }else{
                                downServers++;
                            }
                            String health = s.getHealthStatus();
                            if(health.equals("HEALTHY")){
                                healthy++;
                            }
                            else if(health.equals("WARNING")){
                                warning++;
                            }else{
                                critical++;
                            }
                        }
                        System.out.println("\n==============================================");
                        System.out.println("      Infrastructure Monitoring Dashboard");
                        System.out.println("==============================================");

                        System.out.println("Total Servers      : " + servers.size());
                        System.out.println("Servers UP         : " + upServers);
                        System.out.println("Servers DOWN       : " + downServers);

                        System.out.println("Healthy Servers    : " + healthy);
                        System.out.println("Warning Servers    : " + warning);
                        System.out.println("Critical Servers   : " + critical);

                        System.out.println();

                        System.out.println("Average CPU Usage  : " + (totalCPU / servers.size()) + "%");
                        System.out.println("Average Memory     : " + (totalMemory / servers.size()) + "%");
                        System.out.println("Average Disk       : " + (totalDisk / servers.size()) + "%");

                        System.out.println("==============================================");
                    }
                    break;

                case 7:

                    if (servers.isEmpty()) {
                        System.out.println("\nNo Servers Available.");
                        break;
                    }

                    try {

                        PrintWriter writer = new PrintWriter(new FileWriter("reports/monitoring_report.txt"));

                        writer.println("==========================================");
                        writer.println(" Infrastructure Monitoring Report");
                        writer.println("==========================================");

                        for (Server s : servers) {
                            s.updateUsage();

                        writer.println("------------------------------------------");
                        writer.println("Server Name : " + s.serverName);
                        writer.println("IP Address  : " + s.ipAddress);
                        writer.println("CPU Usage   : " + s.cpuUsage + "%");
                        writer.println("Memory Usage: " + s.memoryUsage + "%");
                        writer.println("Disk Usage  : " + s.diskUsage + "%");

                        if (s.status) {
                        writer.println("Status      : UP");
                        } else {
                        writer.println("Status      : DOWN");
                    }
                        writer.println("Health      : " + s.getHealthStatus());
                        writer.println("------------------------------------------");
                        writer.println();
                    }

                    writer.close();

                        System.out.println("\nReport Generated Successfully!");
                        System.out.println("Saved in reports/monitoring_report.txt");

                    } catch (IOException e) {

                        System.out.println("Error generating report: " + e.getMessage());

                    }

                    break;

                case 8:
                    System.out.println("Thank You!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
        sc.close();
    }
}
