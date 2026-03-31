package test;

import archilog.Systeme;
import vues.VueListeReseaux;
import vues.VueReseau;
import javafx.application.Application;
import javafx.stage.Stage;
/**
 * Classe de test pour lancer les deux vues JavaFX
 * et vérifier l'interaction avec la façade Systeme.
 */
public class InterfaceTest extends Application {
	@Override
    public void start(Stage primaryStage) throws Exception {
        // Création de la façade
        Systeme systeme = new Systeme();

        // --- Vue Liste Réseaux ---
        VueListeReseaux vueListe = new VueListeReseaux();
        vueListe.setSysteme(systeme); // on attache la façade
        Stage stageListe = new Stage();
        vueListe.start(stageListe);

        // --- Vue Réseau Détail ---
        VueReseau vueReseau = new VueReseau();
        vueReseau.setSysteme(systeme); // on attache la même façade
        Stage stageReseau = new Stage();
        vueReseau.start(stageReseau);
    }

    public static void main(String[] args) {
        launch(args); // démarre JavaFX
    }

}
