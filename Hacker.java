// File: Hacker.java
// Kategori: Subclass dari Agent dan Implementasi dari Hackable

public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // POLYMORPHISM: Override keunikan serangan Hacker
    @Override
    public void ultimateSkill() {
        System.out.println("[" + name + "] Menyebarkan Virus EMP!");
    }

    // Implementasi dari Interface Hackable
    @Override
    public void bypassFirewall() {
        System.out.println("[" + name + "] Firewall jebol dalam 3 detik.");
    }
}