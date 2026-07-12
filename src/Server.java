import java.util.Random;
public class Server {

    String serverName;
    String ipAddress;
    int cpuUsage;
    int memoryUsage;
    int diskUsage;
    boolean status;

    Random random = new Random();

    Server(String serverName, String ipAddress) {

        this.serverName = serverName;
        this.ipAddress = ipAddress;

        cpuUsage = 0;
        memoryUsage = 0;
        diskUsage = 0;
        status = true;   
    }
    public void updateUsage(){
        cpuUsage = random.nextInt(101);
        memoryUsage = random.nextInt(101);
        diskUsage = random.nextInt(101);

        status = random.nextInt(10) != 0;
    }
    public void displayInfo(){
       System.out.println("----------------------------------------");
        System.out.println("Server Name : " + serverName);
        System.out.println("IP Address  : " + ipAddress);
        System.out.println("CPU Usage   : " + cpuUsage + "%");
        System.out.println("Memory Usage: " + memoryUsage + "%");
        System.out.println("Disk Usage  : " + diskUsage + "%");

        if(status){
            System.out.println("Status      : UP");
        }else{
            System.out.println("Status      : DOWN");
        }
          System.out.println("----------------------------------------");

    }
    public void checkHealth(){
        if(!status){
            System.out.println("Alert : Server is DOWN!");
        }
        if(cpuUsage >= 85){
            System.out.println("Alert : High CPU Usage!");
        }
        if(memoryUsage >= 90){
            System.out.println("Alert : High Memory Usage!");
        }
        if(diskUsage >= 95){
            System.out.println("Alert : Disk Almost Full!");
        }
    }
    public String getHealthStatus(){
        if(!status){
            return "DOWN";
        }
        if(cpuUsage >= 90 || memoryUsage >= 90 || diskUsage >= 95){
            return "CRITICAL";
        }
        if(cpuUsage >= 70 || memoryUsage >= 70 || diskUsage >= 80){
            return "WARNING";
        }
        return "HEALTHY";
    }

}