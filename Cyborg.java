// File: Cyborg.java
// Kategori: Subclass dari Agent

public class Cyborg extends Agent {

    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // POLYMORPHISM: Override keunikan serangan Cyborg
    @Override
    public void ultimateSkill() {
        System.out.println("[" + name + "] Menembakkan Laser Plasma!");
    }
}