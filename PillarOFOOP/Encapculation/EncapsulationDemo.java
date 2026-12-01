package PillarOFOOP.Encapculation;

class EncapsulationDemo {
    public static void main(String[] args) {
        Bank bank = new Bank();
        System.out.println(bank.addBalance(1000334.576));
        System.out.println(bank.withDraw(1000334.576));
        System.out.println(bank.withDraw(123));
        System.out.println(bank.addBalance(18894756.567));
        System.out.println(bank.withDraw(23467));
    }
}

class Bank{
    private double bankBalance;

    public String addBalance(double bal) {
        bankBalance += bal;
        return """
                Your current balance is : %f
                """.formatted(bankBalance);
    }

    public String withDraw(double bal) {
        if(bankBalance < bal) return "Not Enough Balance \n";
        bankBalance -= bal;
        return """
                Remaining Balance is %f
                """.formatted(bankBalance);
    }

}
