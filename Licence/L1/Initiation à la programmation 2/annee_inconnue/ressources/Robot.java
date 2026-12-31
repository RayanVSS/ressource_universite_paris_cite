public class Robot {

    String nom;
    int id;
    int missions;
    int maxMissions;

    public Robot(String nom, int id, int maxMissions) {
        this.nom = nom;
        this.id = id;
        this.missions = 0;
        this.maxMissions = maxMissions;
    }
}
