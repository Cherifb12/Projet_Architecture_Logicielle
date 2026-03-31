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

public class VueListeReseaux extends Application implements Observer {
    private Systeme systeme;
    private ListView<String> listeView;
    private ObservableList<String> reseauxObs;
    
    private TextField nomField;
    private TextField addrField;
    private TextField currentNomField;
    private TextField currentAddrField;
    private Button modifierBtn;
    private String reseauActuel = null;

    public VueListeReseaux() {
        this.systeme = null; // sera injecté avant launch
    }

    public void setSysteme(Systeme sys) {
        this.systeme = sys;
        this.systeme.attach(this);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Vue Liste Réseaux");

        listeView = new ListView<>();
        reseauxObs = FXCollections.observableArrayList();
        listeView.setItems(reseauxObs);

        nomField = new TextField();
        nomField.setPromptText("Nom du réseau");

        addrField = new TextField();
        addrField.setPromptText("Adresse");

        Button addBtn = new Button("Ajouter");
        addBtn.setOnAction(e -> {
            if (systeme != null && !nomField.getText().isEmpty() && !addrField.getText().isEmpty()) {
                systeme.ajouterReseau(nomField.getText(), addrField.getText(), 1, 1, true);
                nomField.clear();
                addrField.clear();
            }
        });

        Button delBtn = new Button("Supprimer");
        delBtn.setOnAction(e -> {
            String selected = listeView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                systeme.supprimerReseau(selected);
            }
        });

        
        
     // --- Réseau actuel ---
        currentNomField = new TextField();
        currentNomField.setPromptText("Nom actuel");
        currentAddrField = new TextField();
        currentAddrField.setPromptText("Adresse actuelle");

        modifierBtn = new Button("Modifier");
        modifierBtn.setOnAction(e -> {
            if (reseauActuel != null && systeme != null) {
                String nouveauNom = currentNomField.getText();
                String nouvelleAddr = currentAddrField.getText();
                if (!nouveauNom.isEmpty() && !nouvelleAddr.isEmpty()) {
                    if (systeme.modifierReseau(reseauActuel, nouvelleAddr, 1, 1, true)) {
                        reseauActuel = nouveauNom; // met à jour le nom si changé
                        update(); // rafraîchit la liste
                    }
                }
            }
        });

        VBox currentBox = new VBox(5, new Label("Réseau actuel :"), currentNomField, currentAddrField, modifierBtn);
        currentBox.setPadding(new Insets(10,0,0,0));
        
        
        
        
        
        VBox root = new VBox(10, listeView, nomField, addrField, new HBox(10, addBtn, delBtn));
        root.setPadding(new Insets(10));
        primaryStage.setScene(new Scene(root, 300, 400));
        primaryStage.show();
    }

    @Override
    public void update() {
        reseauxObs.clear();
        if (systeme != null) {
            systeme.getTousLesReseaux().forEach(r -> reseauxObs.add(r.getNom()));
        }
    }
}
