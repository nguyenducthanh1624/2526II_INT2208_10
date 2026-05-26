import java.io.IOException;

public class Account {
    int age;
    double income;
    int credit_score;
    boolean contract;

    /*public Account(){

    }

    public Account(int age, double income, int credit_score, boolean contract){
        setAge(age);
        set
    }*/

    public int getAge(){
        return age;
    }

    public void setAge(int x) throws ArithmeticException{
        if(x < 18 || x > 65){
            //System.out.println("Invalid input");
            throw new ArithmeticException("Invalid input");
            //return;
        }else {
            age = x;
        }
    }

    public double getIncome(){
        return income;
    }

    public void setIncome(double x) throws ArithmeticException{
        if(x < 5.0 || x > 500.0){
            /*System.out.println("Invalid input");
            return;*/
            throw new ArithmeticException("Invalid input");
        }else {
            income = x;
        }
    }

    public int getCredit_score(){
        return credit_score;
    }

    public void setCredit_score(int x) throws ArithmeticException{
        if(x < 300 || x > 850){
            //System.out.println("Invalid input");
            throw new ArithmeticException("Invalid input");
        }else{
            credit_score = x;
        }
    }

    public boolean getContract(){
        return contract;
    }

    public void setContract(boolean x){
        contract = x;
    }

    public String createAccount(int age, double income, int credit_score, boolean contract){
        try{
            setAge(age);
            setIncome(income);
            setCredit_score(credit_score);
            setContract(contract);
        }catch(ArithmeticException e){
            //System.out.println("Invalid input");
            return "Invalid input";

        }
        return "Valid input";
    }

    private int creditScoreRating(int x){
        if(300 <= x && x <= 500){
            return -1; //high risk
        }else if(501 <= x && x <= 700){
            return 0;   //medium risk
        }else if(701 <= x && x <= 850){
            return 1;   //low risk
        }else{
            return 10000;
            //Throw exception ?
        }
    }

    //write assess func here
    public String assess(double income, int credit_score, boolean contract){
        int risk = creditScoreRating(credit_score);
        if(risk == -1){
            return "REJECT";
        }
        if(income < 15.0){
            if(risk == 0){
                return "REJECT";
            }

            if(risk == 1){
                if(contract){
                    return "MANUAL REVIEW";
                }else{
                    return "REJECT";
                }
            }
        }else{
            if(risk == 0 || risk == 1){
                if(contract){
                    return "APPROVE";
                }else {
                    return "MANUAL REVIEW";
                }
            }
        }
        return "REJECT";
    }

}
