// File: GuildMain.java
// Kategori: Main Class / Entry Point / Arena Uji Coba

public class GuildMain {
    public static void main(String[] args) {
        System.out.println("=== NEO-MEDAN CITY: GUILD DEFENSE SYSTEM INITIALIZED ===\n");

        // POLYMORPHISM: Upcasting objek Hacker dan Cyborg ke dalam Array bertipe Agent
        Agent[] guildRoster = new Agent[2];
        guildRoster[0] = new Hacker("Haxor_01", 100);
        guildRoster[1] = new Cyborg("CyberDyne_X", 150);

        // Loop untuk mengeksekusi aksi secara dinamis
        for (Agent agent : guildRoster) {
            System.out.println("--- Mengaktifkan Agen: " + agent.name + " (HP: " + agent.getHp() + ") ---");
            
            // Memanggil ultimate skill secara polimorfis
            agent.ultimateSkill();

            // INSTANCEOF & DOWNCASTING: Cek apakah agen memiliki kemampuan meretas
            if (agent instanceof Hackable) {
                Hackable hackerAgent = (Hackable) agent; // Downcasting aman
                hackerAgent.bypassFirewall();
            }
            System.out.println();
        }

        // UJI COBA SETTER HP & EXCEPTION HANDLING
        System.out.println("=== SIMULASI SERANGAN VIRUS AI ===");
        try {
            System.out.println("Menyerang " + guildRoster[1].name + "...");
            // Mengurangi HP Cyborg secara drastis hingga minus untuk memicu Exception
            guildRoster[1].setHp(-20); 
            
        } catch (DeadAgentException e) {
            // Menangkap dan menampilkan pesan tanpa membuat aplikasi crash/meledak
            System.err.println(e.getMessage());
        }

        System.out.println("\n=== SIMULASI SELESAI: SISTEM TETAP BERJALAN AMAN ===");
    }
}