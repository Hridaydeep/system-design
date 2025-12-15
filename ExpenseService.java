class ExpenseService{
    private BalanceSheet balanceSheet= new BalanceSheet();
    public void addExpense(String type,User paidBy,double amount, List<Split>splits){
        if(type.equals("EQUAL")){
            double share= amount/splits.size();
            for(Splits s: splits) s.setAmount(share);
        }
        else if(type.equals("PERCENT")){
            for(Split s:splits){
                double share=((PercentSplit) s).getPercent()*amount/100.0;
                s.setAmount(share);
            }
        }
        Expense expense= new Expense(paidBy,amount,splits);
        for(Split s : splits){
            if(!s.getUser().id.equals(paidBy.id)){
                balanceSheet.update(paidBy.id,s.getUser().id,s.getAmount());
            }
        }
    }
    public void showBalance(){
        balanceSheet.printBalances();
    }
}