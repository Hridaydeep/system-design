public class SplitwiseApp{
    public static void main(String Args[]){
        User u1= new User("u1","Hriday");
        User u2= new User("u2","Deep");
        User u3= new User("u3","Bora");
        User u1= new User("u1","Hriday");
        ExpenseService service= new ExpenseService();
        List<Split> splits= List.of(new EqualSplit(u2),new EqualSplit(u3));
        service.addExpense("EQUAL",u1,300,splits);

        service.showBalance();
    }
}