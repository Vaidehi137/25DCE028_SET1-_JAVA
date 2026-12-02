
package club.model;

public class PremiumMembership extends Membership
        implements Freezable{
    private int frozenDays=0;
    public PremiumMembership(String name,int months){
        super(name, months);
    }
    @Override
    public String type(){
        return "PREMIUM";
    }
    @Override
    double monthlyFee(){
        return 2500;
    }
       @Override
         public double totalFee(){
           double total=super.totalFee();
             if (getMonths()>=6){
               total=total-(total*10/100);
        }
        return total;
    }
        @Override
            public void freeze(int days) throws FreezeLimitException{
               int left=MAX_FREEZE_DAYS-frozenDays;
                 if (days<=0||days>left){
                 throw new FreezeLimitException(
                "Freeze limit exceeded:only "+left+"day(s)left"      
            );
        }
    frozenDays=frozenDays+days;
    }

    @Override
    public int getFrozenDays(){
        return frozenDays;
    }
}