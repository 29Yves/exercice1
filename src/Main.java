
class Contact {
    String name;
    String phoneNumber;
}

class ContactsManager {
    Contact [] myFriends; // le tableau pour stocker les contacts
    int friendsCount; // c'est  pour compter le nombre de contact ajoutés

    // Ça c'est le constructeur (Slide 34)
    ContactsManager() {
        this.friendsCount = 0; // au début y'a personne, donc 0
        this.myFriends = new Contact[500]; // le nombre max de contact à ajouter
    }

    // Ça c'est pour ajouter quelqu'un dans le tableau (Slide 35)
    void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++; //
    }

    // Ça c'est pour chercher un nom dans la liste
    Contact searchContact(String searchName) {
        // On fait le tour du tableau avec une boucle for
        for(int i = 0; i < friendsCount; i++) {
            // on utilise .equals() pour comparer le texte
            if(myFriends[i].name.equals(searchName)) {
                return myFriends[i]; // là on l'a trouvé
            }
        }
        return null; // si on arrive là, c'est qu'il n'est pas là
    }
}


public class Main {
    public static void main(String[] args) {
        // On crée l'objet pour commencer à travailler
        ContactsManager monGereTout = new ContactsManager();

        // On crée le premier contact
        Contact premierPote = new Contact();
        premierPote.name = "Kouadio";
        premierPote.phoneNumber = "0708432145";

        monGereTout.addContact(premierPote);

        // On crée des listes et les autres contacts restants
        String[] listeNoms = {"Binta", "Kouassi", "Touré", "Mariam"};
        String[] listeNumeros = {"0589874125", "0709132547", "0101157845", "0706895447"};

        for (int k = 0; k < 4; k++) {
            Contact unAmi = new Contact();
            unAmi.name = listeNoms[k];
            unAmi.phoneNumber = listeNumeros[k];
            monGereTout.addContact(unAmi);
        }

        // On vérifie que  la recherche marche bien
        String quiOnCherche = "Kouadio";
        Contact laTrouvaille = monGereTout.searchContact(quiOnCherche);

        // On affiche le résultat
        if (laTrouvaille != null) {
            System.out.println("C'est bon ! Le numero de " + quiOnCherche + " est : " + laTrouvaille.phoneNumber);
        } else {
            // Si on s'est trompé de nom ça affiche ce message
            System.out.println("Mince, " + quiOnCherche + " n'est pas dans la liste.");
        }
    }
}