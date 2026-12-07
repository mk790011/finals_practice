package finals_practice.exam1;

public class Service {
    private String name;
    private ServiceType serviceType; 
    private long cost; 

    public Service(ServiceType serviceType, String name, long cost){
        this.serviceType = serviceType; 
        this.name = name; 
        this.cost = cost; 
    }

    public long getCost(){return this.cost;}
    public String getName(){return this.name;}
    public ServiceType getServiceType(){return this.serviceType;}
}
