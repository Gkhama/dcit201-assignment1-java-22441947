// my name: Georgeo Khama
// student id: 22441947
// question 1 - encapsulation
public class WalletTest {

    // little helper so I don't keep typing println
    static void check(String what, boolean result) {
        System.out.println(what + " -> " + result);
    }

    public static void main(String[] args) {
        System.out.println("===== Q1 wallet test =====");

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0207654321", "4321");

        System.out.println("-- deposits --");
        check("valid deposit 5000 to ama", ama.deposit(5000));
        check("invalid deposit -100 to ama", ama.deposit(-100));
        check("invalid deposit 0 to ama", ama.deposit(0));

        System.out.println("-- withdrawals --");
        check("withdraw 500 with WRONG pin", ama.withdraw(500, "0000"));
        check("successful withdraw 1000", ama.withdraw(1000, "1234"));
        check("withdraw more than balance (99999)", ama.withdraw(99999, "1234"));

        System.out.println("-- transfer --");
        check("transfer 500 from ama to kwame", ama.transfer(kwame, 500, "1234"));
        check("transfer to null", ama.transfer(null, 100, "1234"));
        check("transfer to self", ama.transfer(ama, 100, "1234"));

        System.out.println("-- daily limit --");
        check("deposit 5000 more to ama", ama.deposit(5000));
        // ama has withdrawn 1000 so far, 4500 more would break the 5000 limit
        check("withdraw 4500 (breaks daily limit)", ama.withdraw(4500, "1234"));
        check("withdraw 4000 (still ok, total 5000)", ama.withdraw(4000, "1234"));

        System.out.println("-- pin change --");
        check("change pin with wrong old pin", ama.changePin("9999", "5678"));
        check("change pin 1234 -> 5678", ama.changePin("1234", "5678"));
        check("change pin to 3 digit pin", ama.changePin("5678", "123"));
        check("old pin 1234 now works?", ama.withdraw(10, "1234"));
        check("new pin 5678 works?", ama.withdraw(10, "5678"));

        System.out.println("-- invalid phone --");
        try {
            MoMoWallet bad = new MoMoWallet("Bad Phone", "12345", "1234");
            System.out.println("ERROR: bad phone was NOT caught");
        } catch (IllegalArgumentException e) {
            System.out.println("caught bad phone: " + e.getMessage());
        }
        try {
            MoMoWallet bad2 = new MoMoWallet("Bad Pin", "0241111111", "12");
            System.out.println("ERROR: bad pin was NOT caught");
        } catch (IllegalArgumentException e) {
            System.out.println("caught bad pin: " + e.getMessage());
        }

        System.out.println("-- final state --");
        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("ama txns: " + ama.getTransactionCount());
        System.out.println("kwame txns: " + kwame.getTransactionCount());
        System.out.println("ama masked phone: " + ama.getMaskedPhone());
    }
}