package finals_practice.exam1;

public interface Insurance {
    String getName();
    boolean serviceIsCovered(Service serive);
    long amountPaid(Claim claim); 
}
