public class MainGuild {

    public static void main(String[] args) {

        GuildBoard guild = new GuildBoard();

        guild.addMember(new Hero("Arthur"));
        guild.addMember(new Hero("Lancelot"));
        guild.addMember(new Hero("Merlin"));

        guild.terbitkanMisi("Menaklukkan Naga");
    }
}