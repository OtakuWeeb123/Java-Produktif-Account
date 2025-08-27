public class Bond{
    public String name;
    public double balance, rate;
    public int term, monthsRemaining;
    
    public void setTermAndRate (int t){
        if(t<=0 && t<12)
            rate = 000.5;
        else if(t>=12 && t<24)
            rate = 000.10;
        else if(t>=24 && t<36)
            rate = 000.15;
        else if(t>=36 && t<48)
            rate = 000.20;
        else if(t>=60 && t<72)
            rate = 000.25;
        else if(t>=72 && t<84)
            rate = 000.30;
        else{
            System.out.println("Invalid Term!");
            t = 0;
        }   
    term = t;
    monthsRemaining = t;  
    }
    public void earnInterest(){
        if (monthsRemaining > 0){
            balance += balance * rate / 12;
            monthsRemaining--;
            System.out.println("Balance: $" + balance);
            System.out.println("Rate:" + rate);
            System.out.println("Months Remaining:" + monthsRemaining);
        } else {
            System.out.println("Bond Matured.");
        }
    }
}
