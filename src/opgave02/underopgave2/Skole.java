package opgave02.underopgave2;

import opgave02.Studerende;

import java.util.HashSet;
import java.util.Set;

public class Skole {
    private String navn;
    private Set<Studerende> studerendeSet;

    public Skole(String navn) {
        this.navn = navn;
        this.studerendeSet = new HashSet<>();
    }

    public String getNavn() {
        return navn;
    }

    public void addStuderende(opgave02.Studerende studerende) {
            studerendeSet.add(studerende);
        }

    public void removeStuderende(opgave02.Studerende studerende) {
            studerendeSet.remove(studerende);
        }


    public double gennemsnit() {
        double samletSum = 0.0;
        int antalKaraktere = 0;
        for (opgave02.Studerende s : studerendeSet) {
            for (int karakter : s.getKarakterer()) {
                samletSum += karakter;
                antalKaraktere++;
            }

        }
        if (antalKaraktere == 0) {
            return 0.0;
        } else {
            return samletSum / antalKaraktere;
        }
    }

    public opgave02.Studerende findStuderende(int studieNr) {
        for (Studerende s : this.studerendeSet) {
            if (s.getStudieNr() == studieNr) {
                return s;
            }
        }
        return null;
    }
}
