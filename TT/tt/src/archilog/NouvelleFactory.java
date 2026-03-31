package archilog;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
/**
 * Factory permettant de charger des réseaux à partir d'un fichier JSON.
 */
public class NouvelleFactory {
	
	/**
     * Charge une liste de réseaux depuis un fichier JSON.
     *
     * @param cheminFichier chemin du fichier JSON à lire
     * @return liste de réseaux valides
     */
    public static List<Reseau> chargerReseauxDepuisJSON(String cheminFichier) {
        List<Reseau> liste = new ArrayList<>();

        try {
            // Lire tout le fichier
            String contenu = Files.readString(Paths.get(cheminFichier));
            JSONArray jsonReseaux = new JSONArray(contenu);

            // Parcourir chaque réseau
            for (int i = 0; i < jsonReseaux.length(); i++) {
                JSONObject rObj = jsonReseaux.getJSONObject(i);

                String nom = rObj.getString("nom");
                String adresse = rObj.getString("adresse");
                int masque = rObj.getInt("masque");

                // Créer le réseau
                Reseau r = new Reseau(nom, adresse, 1, masque);

                // --- Créer les switchs ---
                List<SwitchReseau> switchs = new ArrayList<>();
                JSONArray jsonSwitchs = rObj.getJSONArray("switchs");
                for (int s = 0; s < jsonSwitchs.length(); s++) {
                    JSONObject swObj = jsonSwitchs.getJSONObject(s);
                    switchs.add(new SwitchReseau(swObj.getInt("ip"), swObj.getBoolean("manage")));
                }

                // --- Créer les machines ---
                List<Machine> machines = new ArrayList<>();
                JSONArray jsonMachines = rObj.getJSONArray("machines");
                for (int m = 0; m < jsonMachines.length(); m++) {
                    JSONObject macObj = jsonMachines.getJSONObject(m);
                    int switchIndex = macObj.getInt("switchIndex");
                    SwitchReseau sw = switchs.get(switchIndex);

                    machines.add(new Machine(macObj.getInt("ip"), macObj.getString("nom"), sw));
                }

                r.setLesSwitchs(switchs);
                r.setLesMachines(machines);

                // Vérification
                List<String> rapport = VerifRes.verifierReseau(adresse, masque,
                        switchs.stream().map(SwitchReseau::getNumeroIp).toList(),
                        machines.stream().map(Machine::getNumeroIp).toList());

                boolean valide = rapport.stream().allMatch(msg -> msg.contains("VALIDE") || msg.contains("aucun doublon"));
                if (valide) {
                    liste.add(r);
                } else {
                    System.out.println("Réseau invalide ignoré : " + nom);
                    rapport.forEach(System.out::println);
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur lecture JSON : " + e.getMessage());
        }

        return liste;
    }
}
