package archilog;

import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

public class VerifRes {
	public static final int MASQUE_16 = 16;
    public static final int MASQUE_24 = 24;
    public static final int MASQUE_25 = 25;
    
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

