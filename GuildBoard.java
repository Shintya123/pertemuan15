import java.util.ArrayList;
import java.util.List;

public class GuildBoard {

    private List<GuildMember> members = new ArrayList<>();

    public void addMember(GuildMember m) {
        members.add(m);
    }

    public void terbitkanMisi(String namaMisi) {

        // Memanggil LoggerSingleton agar semua pencatatan misi menggunakan
        // satu objek logger yang sama (Singleton).
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan: " + namaMisi);

        for (GuildMember member : members) {
            member.terimaMisi(namaMisi);
        }
    }
}
