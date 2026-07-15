package modul5.abstrak;

public class Shopipedia {
public static void main(String[] args) {
ShopiPay shopiCard = new ShopiPay();
Customer miki = new Customer(shopiCard);
miki.deposit(10000);
miki.pay(2000);
miki.pay(3000);
miki.deposit(1000);
miki.pay(7000);
System.out.println("------------------");
Opo opoCard = new Opo();
Customer dono = new Customer(opoCard);
dono.deposit(10000);
dono.pay(2000);
dono.pay(3000);
dono.deposit(1000);
dono.pay(7000);

System.out.println("------------------");
Emoney krisCard = new Kris();
Customer budi = new Customer(krisCard);

budi.deposit(10000);
budi.pay(2000);
budi.pay(3000);
budi.deposit(1000);
budi.pay(7000);
System.out.println("------------------");

Emoney krisAnonymous = new Emoney() {
    { this.name = "Kris"; }

    @Override
    public void topUp(double amount) {
        System.out.println("Top up: " + amount);
        this.balance += (amount + (0.05 * amount));
        this.balance();
    }

    @Override
    public void pay(double amount) {
        double amountToPay = amount - (0.03 * amount);
        if (this.balance > amountToPay) {
            this.balance -= amountToPay;
            System.out.printf("Pay " + amount);
            System.out.println(" using " + this.name);
        } else System.out.println("Not enough balance.");
        this.balance();
    }
};
Customer siti = new Customer(krisAnonymous);
siti.deposit(10000);
siti.pay(2000);
siti.pay(3000);
siti.deposit(1000);
siti.pay(7000);
//Maulana Ilham Al Amin
//255150407111099
System.out.println("------------------");

}
}