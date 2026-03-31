package vues;

import archilog.*;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class VueReseau extends Application implements Observer {
    private Systeme systeme;
    private ComboBox<String> selectReseau;
    private TextArea detailsArea;
    private String reseauSelectionne = null;

    public VueReseau() {
        this.systeme = null; // sera injecté avant launch
    }

    public void setSysteme(Systeme sys) {
        this.systeme = sys;
        this.systeme.attach(this);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Vue Réseau Détail");

        selectReseau = new ComboBox<>();
        detailsArea = new TextArea();
        detailsArea.setEditable(false);

        selectReseau.setOnAction(e -> afficherDetails(selectReseau.getValue()));

        VBox root = new VBox(10, selectReseau, detailsArea);
        root.setPadding(new Insets(10));
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();

        update();
    }

    private void afficherDetails(String nomReseau) {
        if (nomReseau != null && systeme != null) {
            String texte = systeme.afficherToutesMachines(nomReseau);
            detailsArea.setText(texte);
        }
    }

    @Override
    public void update() {
        ObservableList<String> items = FXCollections.observableArrayList();
        if (systeme != null) {
            systeme.getTousLesReseaux().forEach(r -> items.add(r.getNom()));
        }
        selectReseau.setItems(items);
        if (!items.isEmpty() && selectReseau.getValue() == null) {
            selectReseau.getSelectionModel().select(0);
            afficherDetails(items.get(0));
        }
    }
}
