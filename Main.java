//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Account a = new Account();
        //System.out.println("ssssssssssssss");
        System.out.println(a.createAccount(17, 252.5, 575, true));
        System.out.println(a.createAccount(66, 252.5,575,true));
        System.out.println(a.createAccount(41,4.9, 575, true));
        System.out.println(a.createAccount(41,500.1,575, true));
        System.out.println(a.createAccount(41,252.5, 299,true));
        System.out.println(a.createAccount(41,252.5,851, true));
    }
}