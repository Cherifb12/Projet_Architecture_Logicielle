package archilog;

import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
/**
 * Classe utilitaire pour vérifier la validité d'un réseau,
 * incluant adresse, masque, IP et unicité.
 */
public class VerifRes {
	/** Masque réseau 16 bits. */
	public static final int MASQUE_16 = 16;
	/** Masque réseau 24 bits. */
    public static final int MASQUE_24 = 24;
    /** Masque réseau 25 bits. */
    public static final int MASQUE_25 = 25;
    /**
     * Vérifie la validité d'une adresse IP.
     *
     * @param adresse adresse IP à vérifier
     * @param rapport liste des messages de rapport
     */
    public static void verifierAdresse(String adresse, List<String> rapport) {

        if (adresse == null) {
            rapport.add(EnumVerif.ADRESSE_ABSENTE + " : adresse manquante");
            return;
        }

        if (adresse.endsWith(".")) {
            rapport.add(EnumVerif.ADRESSE_INVALIDE_FORMAT + " : terminaison par '.'");
            return;
        }

        String[] octets = adresse.split("\\.");
        if (octets.length != 3 && octets.length != 4) {
            rapport.add(EnumVerif.ADRESSE_INVALIDE_FORMAT + " : mauvais nombre d'octets");
            return;
        }

        try {
            for (String o : octets) {
                int val = Integer.parseInt(o);
                if (val < 0 || val > 255) {
                    rapport.add(EnumVerif.ADRESSE_INVALIDE_OCTET + " : " + val);
                    return;
                }
            }
        } catch (NumberFormatException e) {
            rapport.add(EnumVerif.ADRESSE_INVALIDE_FORMAT + " : non numérique");
            return;
        }

        rapport.add(EnumVerif.ADRESSE_VALIDE + " : " + adresse);
    }
    
    /**
     * Vérifie la validité d'un masque réseau.
     *
     * @param masque masque à vérifier
     * @param rapport liste des messages de rapport
     */
    public static void verifierMasque(Integer masque, List<String> rapport) {

        if (masque == null) {
            rapport.add(EnumVerif.MASQUE_ABSENT + " : masque manquant");
            return;
        }

        if (masque != MASQUE_16 && masque != MASQUE_24 && masque != MASQUE_25) {
            rapport.add(EnumVerif.MASQUE_INVALIDE + " : " + masque);
            return;
        }

        rapport.add(EnumVerif.MASQUE_VALIDE + " : " + masque);
    }
    /**
     * Vérifie que les IP sont valides par rapport au masque.
     *
     * @param ips liste des IP
     * @param masque masque du réseau
     * @param type type de machine ("Switchs" ou "Machines")
     * @param rapport liste des messages de rapport
     */
    public static void verifierNumerosIp(List<Integer> ips, int masque, String type, List<String> rapport) {

        if (ips == null || ips.isEmpty()) {
            rapport.add(EnumVerif.IP_ABSENTE + " : liste vide (" + type + ")");
            return;
        }

        int maxHost = (1 << (32 - masque)) - 1;
        boolean ok = true;

        for (Integer ip : ips) {
            if (ip == null) {
                rapport.add(EnumVerif.IP_ABSENTE + " : IP absente (" + type + ")");
                ok = false;
            } else if (ip < 1 || ip > maxHost) {
                rapport.add(EnumVerif.IP_HORS_MASQUE + " : " + ip + " (" + type + ")");
                ok = false;
            }
        }

        if (ok) {
            rapport.add(EnumVerif.IPS_VALIDES + " : " + type);
        }
    }
    /**
     * Vérifie l'unicité des IPs entre switchs et machines.
     *
     * @param ipsSwitchs liste des IP des switchs
     * @param ipsMachines liste des IP des machines
     * @param rapport liste des messages de rapport
     */
    public static void verifierUnicite(List<Integer> ipsSwitchs, List<Integer> ipsMachines, List<String> rapport) {

        Set<Integer> set = new HashSet<>();
        boolean ok = true;

        for (Integer ip : ipsSwitchs) {
            if (!set.add(ip)) {
                rapport.add(EnumVerif.DOUBLON_SWITCH + " : IP " + ip);
                ok = false;
            }
        }
        for (Integer ip : ipsMachines) {
            if (!set.add(ip)) {
                rapport.add(EnumVerif.DOUBLON_MACHINE + " : IP " + ip);
                ok = false;
            }
        }

        if (ok) {
            rapport.add(EnumVerif.IP_UNIQUES + " : aucun doublon");
        }
    }
    /**
     * Vérifie un réseau complet (adresse, masque, IP, unicité).
     *
     * @param adresse adresse du réseau
     * @param masque masque du réseau
     * @param ipsSwitchs liste des IPs des switchs
     * @param ipsMachines liste des IPs des machines
     * @return liste des messages de rapport
     */
    public static List<String> verifierReseau(String adresse, Integer masque,
            List<Integer> ipsSwitchs, List<Integer> ipsMachines) {
    		List<String> rapport = new ArrayList<>();
    		verifierAdresse(adresse, rapport);
    		verifierMasque(masque, rapport);
    		verifierNumerosIp(ipsSwitchs, masque, "Switchs", rapport);
    		verifierNumerosIp(ipsMachines, masque, "Machines", rapport);
    		verifierUnicite(ipsSwitchs, ipsMachines, rapport);
    		return rapport;
}
    
}

