
package ecole;

public class Enseignant extends Personne {

    private String specialite;
    private int nbHeures;

    // Constructeur
    public Enseignant(String nom, String prenom, String email,
                      String specialite, int nbHeures) {

        super(nom, prenom, email);
        this.specialite = specialite;
        this.nbHeures = nbHeures;
    }

    // Définir le rôle
    @Override
    public String getRole() {
        return "Enseignant";
    }

    // Afficher les informations
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Specialite : " + specialite);
        System.out.println("Nombre d'heures : " + nbHeures);
    }
}

