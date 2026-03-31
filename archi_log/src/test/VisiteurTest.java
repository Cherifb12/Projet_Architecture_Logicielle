package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import archilog.AfficheListeMachine;
import archilog.AfficheSwitch;
import archilog.Machine;
import archilog.Reseau;
import archilog.SwitchReseau;

import java.util.ArrayList;
import java.util.List;

public class VisiteurTest {
	@Test
    public void testAfficheListeMachine() {
        // Création d'un switch et de deux machines
        SwitchReseau sw = new SwitchReseau(1, true);
        Machine m1 = new Machine(2, "Machine1", sw);
        Machine m2 = new Machine(3, "Machine2", sw);

        List<Machine> machines = new ArrayList<>();
        machines.add(m1);
        machines.add(m2);

        List<SwitchReseau> switchs = new ArrayList<>();
        switchs.add(sw);

        Reseau reseau = new Reseau("ReseauTest", "192.168.1.0", 1, 24);
        reseau.setLesSwitchs(switchs);
        reseau.setLesMachines(machines);

        // Appliquer le visiteur ListeMachine
        AfficheListeMachine visiteur = new AfficheListeMachine();
        reseau.applique(visiteur);

        String texte = visiteur.getTexte();
        System.out.println(texte);

        assertTrue(texte.contains("Machine1"));
        assertTrue(texte.contains("Machine2"));
        assertTrue(texte.contains("Switch : 1"));
    }

    @Test
    public void testAfficheSwitch() {
        // Création d'un switch et de deux machines
        SwitchReseau sw1 = new SwitchReseau(1, true);
        SwitchReseau sw2 = new SwitchReseau(2, false);

        Machine m1 = new Machine(2, "Machine1", sw1);
        Machine m2 = new Machine(3, "Machine2", sw2);

        List<Machine> machines = new ArrayList<>();
        machines.add(m1);
        machines.add(m2);

        List<SwitchReseau> switchs = new ArrayList<>();
        switchs.add(sw1);
        switchs.add(sw2);

        Reseau reseau = new Reseau("ReseauSwitchTest", "192.168.2.0", 1, 24);
        reseau.setLesSwitchs(switchs);
        reseau.setLesMachines(machines);

        // Appliquer le visiteur Switch
        AfficheSwitch visiteur = new AfficheSwitch();
        reseau.applique(visiteur);

        String texte = visiteur.getTexte();
        System.out.println(texte);

        assertTrue(texte.contains("Switch IP : 1"));
        assertTrue(texte.contains("Switch IP : 2"));
        assertTrue(texte.contains("Machine1"));
        assertTrue(texte.contains("Machine2"));
    }
}