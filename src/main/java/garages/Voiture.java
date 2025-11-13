package garages;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
@RequiredArgsConstructor
@ToString
public class Voiture {

    @Getter
    @NonNull
    private final String immatriculation;

    @ToString.Exclude // On ne veut pas afficher les stationnements dans toString
    private final List<Stationnement> myStationnements = new LinkedList<>();

    /**
     * Fait rentrer la voiture au garage
     * Précondition : la voiture ne doit pas être déjà dans un garage
     *
     * @param g le garage où la voiture va stationner
     * @throws IllegalStateException Si déjà dans un garage
     */
    public void entreAuGarage(Garage g) throws IllegalStateException {
        if (estDansUnGarage()) {
            throw new IllegalStateException("La voiture est déjà dans un garage !");
        }
        Stationnement s = new Stationnement(this, g);
        myStationnements.add(s);
    }

    /**
     * Fait sortir la voiture du garage
     * Précondition : la voiture doit être dans un garage
     *
     * @throws IllegalStateException si la voiture n'est pas dans un garage
     */
    public void sortDuGarage() throws IllegalStateException {
        if (!estDansUnGarage()) {
            throw new IllegalStateException("La voiture n'est pas actuellement dans un garage !");
        }
        // On termine le dernier stationnement (le plus récent)
        Stationnement dernier = myStationnements.get(myStationnements.size() - 1);
        dernier.terminer();
    }

    /**
     * Calcule l'ensemble des garages visités par cette voiture
     *
     * @return l'ensemble des garages visités par cette voiture
     */
    public Set<Garage> garagesVisites() {
        Set<Garage> garages = new HashSet<>();
        for (Stationnement s : myStationnements) {
            garages.add(s.getGarageVisite());
        }
        return garages;
    }

    /**
     * Détermine si la voiture est actuellement dans un garage
     *
     * @return vrai si la voiture est dans un garage, faux sinon
     */
    public boolean estDansUnGarage() {
        if (myStationnements.isEmpty()) {
            return false;
        }
        Stationnement dernier = myStationnements.get(myStationnements.size() - 1);
        return dernier.estEnCours();
    }

    /**
     * Pour chaque garage visité, imprime le nom de ce garage suivi de la liste des
     * stationnements dans ce garage
     */
    public void imprimeStationnements(PrintStream out) {
        Map<Garage, List<Stationnement>> map = new LinkedHashMap<>();

        // Regrouper les stationnements par garage
        for (Stationnement s : myStationnements) {
            map.computeIfAbsent(s.getGarageVisite(), k -> new ArrayList<>()).add(s);
        }

        // Imprimer chaque garage et ses stationnements
        for (Garage g : map.keySet()) {
            out.println(g + ":");
            for (Stationnement s : map.get(g)) {
                out.println("\t" + s);
            }
        }
    }
}
