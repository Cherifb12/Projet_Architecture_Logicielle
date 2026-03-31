package test;

import org.junit.jupiter.api.Test;

import archilog.VerifRes;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class VerifResTest {

	@Test
    void testAdresseValide() {
        List<String> rapport = new ArrayList<>();
        VerifRes.verifierAdresse("192.168.0.1", rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("ADRESSE_VALIDE")));
    }

    @Test
    void testAdresseInvalideFormat() {
        List<String> rapport = new ArrayList<>();
        VerifRes.verifierAdresse("192.168.", rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("ADRESSE_INVALIDE_FORMAT")));
    }

    @Test
    void testAdresseOctetHorsLimites() {
        List<String> rapport = new ArrayList<>();
        VerifRes.verifierAdresse("256.100.0.1", rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("ADRESSE_INVALIDE_OCTET")));
    }

    @Test
    void testMasqueValide() {
        List<String> rapport = new ArrayList<>();
        VerifRes.verifierMasque(24, rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("MASQUE_VALIDE")));
    }

    @Test
    void testMasqueInvalide() {
        List<String> rapport = new ArrayList<>();
        VerifRes.verifierMasque(23, rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("MASQUE_INVALIDE")));
    }

    @Test
    void testNumerosIpValides() {
        List<String> rapport = new ArrayList<>();
        List<Integer> ips = List.of(1, 2, 3);
        VerifRes.verifierNumerosIp(ips, 24, "Switchs", rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("IPS_VALIDES")));
    }

    @Test
    void testNumerosIpHorsMasque() {
        List<String> rapport = new ArrayList<>();
        List<Integer> ips = List.of(0, 300);
        VerifRes.verifierNumerosIp(ips, 24, "Switchs", rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("IP_HORS_MASQUE")));
    }

    @Test
    void testUnicite() {
        List<String> rapport = new ArrayList<>();
        List<Integer> switchs = List.of(1, 2);
        List<Integer> machines = List.of(3, 4);
        VerifRes.verifierUnicite(switchs, machines, rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("IP_UNIQUES")));
    }

    @Test
    void testUniciteAvecDoublon() {
        List<String> rapport = new ArrayList<>();
        List<Integer> switchs = List.of(1, 2);
        List<Integer> machines = List.of(2, 3); // doublon avec switch
        VerifRes.verifierUnicite(switchs, machines, rapport);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("DOUBLON_MACHINE")));
    }

    @Test
    void testVerifierReseauCompletValide() {
        List<Integer> switchs = List.of(1, 2);
        List<Integer> machines = List.of(3, 4);
        List<String> rapport = VerifRes.verifierReseau("192.168.0.0", 24, switchs, machines);
        assertTrue(rapport.stream().allMatch(msg -> 
                msg.contains("VALIDE") || msg.contains("aucun doublon")));
    }

    @Test
    void testVerifierReseauCompletInvalide() {
        List<Integer> switchs = List.of(1, 2);
        List<Integer> machines = List.of(2, 300); // doublon + IP hors masque
        List<String> rapport = VerifRes.verifierReseau("256.0.0.0", 23, switchs, machines);
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("ADRESSE_INVALIDE_OCTET")));
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("MASQUE_INVALIDE")));
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("DOUBLON_MACHINE")));
        assertTrue(rapport.stream().anyMatch(msg -> msg.contains("IP_HORS_MASQUE")));
    }
}