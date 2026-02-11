package opgave02;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Skole {
    private String navn;
    private List<Studerende> studerendeList;

    public List<Studerende> getStuderendeList() {
        return studerendeList;
    }

    public Skole(String navn) {
        this.navn = navn;
        this.studerendeList = new ArrayList<>();
    }

    public String getNavn() {
        return navn;
    }

    public void addStuderende(Studerende studerende) {
        if (!studerendeList.contains(studerende)) {
            studerendeList.add(studerende);
        }
    }

    public void removeStuderende(Studerende studerende) {
        if (studerendeList.contains(studerende)) {
            studerendeList.remove(studerende);
        }
    }

    public double gennemsnit() {
        double samletSum = 0.0;
        int antalKaraktere = 0;
        for (Studerende s : studerendeList) {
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

    public Studerende findStuderende(int studieNr) {
        for (Studerende s : this.studerendeList) {
            if (s.getStudieNr() == studieNr) {
                return s;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return " Skole: " +
                "navn = '" + navn + '\'' +
                ", studerendeList = " + studerendeList +
                '}';
    }
}

