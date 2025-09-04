public class PrisonTest {
    public static void main(String[] args) {
        // Latihan 1 Bagian 1
        Prisoner bubba = new Prisoner();
        bubba.name = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;

        Prisoner twitch = new Prisoner();
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;

        // Latihan 1 Bagian 2
        System.out.println("bubba == twitch: " + (bubba == twitch));

        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        System.out.println("bubba == twitch (setelah disamakan): " + (bubba == twitch));

        // Latihan 2
        Prisoner bubba2 = new Prisoner();
        bubba2.name = "Bubba";
        bubba2.height = 2.08;
        bubba2.sentence = 4;

        Prisoner twitch2 = new Prisoner();
        twitch2.name = "Twitch";
        twitch2.height = 1.73;
        twitch2.sentence = 3;

        System.out.println("bubba2 == twitch2: " + (bubba2 == twitch2));

        bubba2 = twitch2;
        System.out.println("bubba2 == twitch2 (setelah referensi disamakan): " + (bubba2 == twitch2));
        System.out.println("bubba2.name: " + bubba2.name);
        System.out.println("twitch2.name: " + twitch2.name);

        // Latihan 3 (strings)
        Prisoner bubba3 = new Prisoner();
        bubba3.name = new String("Bubba");
        bubba3.height = 2.08;
        bubba3.sentence = 4;

        Prisoner twitch3 = new Prisoner();
        twitch3.name = new String("Bubba");
        twitch3.height = 2.08;
        twitch3.sentence = 4;

        System.out.println("bubba3.name == twitch3.name (dengan new): " + (bubba3.name == twitch3.name));

        String s1 = "Bubba";
        String s2 = "Bubba";
        System.out.println("s1 == s2 (tanpa new): " + (s1 == s2));
    }
}
