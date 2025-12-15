import java.util.*;
class Expense{
    private User paidBy;
    private double Amount;
    private List<Split> splits;
    public Expense(User paidBy,double amount,List<Split> splits){
        this.paidBy=paidBy;
        this.amount=amount;
        this.splits=splits;
    }

    public List<Split> getSplit() return splits;
    public double getAmount() return amount;
    public User getPaidBy() return paidBy;
}