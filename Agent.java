// File: Agent.java
// Kategori: Abstract Class (Superclass)

public abstract class Agent {
    // ENCAPSULATION: Atribut dilindungi agar tidak diakses sembarangan dari luar
    protected String name;
    private int hp; 

    // Constructor untuk inisialisasi nama dan HP awal agen
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter untuk mengambil nilai HP saat ini
    public int getHp() {
        return this.hp;
    }

    // Setter HP dengan validasi ketat. Melempar exception jika HP <= 0
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            this.hp = 0; // Set ke 0 agar tidak bernilai minus di sistem
            throw new DeadAgentException("⚠️ SYSTEM ERROR: Agen " + this.name + " telah gugur dalam tugas (HP mencapai 0 atau minus)!");
        }
        this.hp = hp;
    }

    // Method abstrak yang wajib di-override oleh setiap subclass agen
    public abstract void ultimateSkill();
}