
package ecole;

public class Main {

    public static void main(String[] args) {

        // Creation de deux etudiants
        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah", "ali@gmail.com", "E001");

        Etudiant e2 = new Etudiant(
            "chaima", "khleifi", "chaima@gmail.com", "E002");

        // Ajouter les notes
        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        // Creation de deux enseignants
        Enseignant ens1 = new Enseignant(
            "Ahmed", "Mansour", "ahmed@gmail.com",
            "Informatique", 20);

        Enseignant ens2 = new Enseignant(
            "Nadia", "Saidi", "nadia@gmail.com",
            "Mathematiques", 18);

        // Tableau polymorphique
        Personne[] personnes = {e1, e2, ens1, ens2};

        // Affichage
        for (Personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();
        }
    }
}

