import java.util.*;

class BalanceSheet{
    private Map<String,Map<String,Double>> balances= new HashMap<>();

    public void update(String paidBy, String owedBy, double amount){
        balance.putIfAbsent(paidBy,new HashMap<>());
        balance.get(paidBy).put(owedBy,balance.get(getPaidBy).getOrDefault(paidBy,0.0)-amount);
    }

    public void printBalances(){
        for(String u1:balances.keySet()){
            for(String us2:balances.get(u1).keySet()){
                double amt= balances.get(u1).get(u2);
                if(amt>0){
                    System.out.println(u2+" Owes "+u1+" Rupees of "+amt);
                }
            }
        }
    }
    
}