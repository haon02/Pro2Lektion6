package opgave01;

import java.util.HashSet;
import java.util.Set;

public class AnvendMetoderPaaHashSet {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(34);
        set.add(12);
        set.add(23);
        set.add(45);
        set.add(67);
        set.add(34);
        set.add(98);
        System.out.println(set);
        set.add(23);
        System.out.println(set);
        set.remove(67);
        System.out.println("Indholdet af mængden efter vi har fjernet 67: " + set);
        System.out.println("Indeholder mængden elementet 23? " + set.contains(23));
        System.out.println("Hvor mange elementer er der i set? " + set.size());
    }
}
