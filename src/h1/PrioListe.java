package h1;

import java.util.ArrayList;

public class PrioListe {
   
    private ArrayList<Patient> patientenOrdner = new ArrayList<Patient>();

    public void addPatient(Patient p) {
       
        if (patientenOrdner.size() == 0) {
            patientenOrdner.add(p);
        } else {
            boolean eingefuegt = false;
            
            for (int i = 0; i < patientenOrdner.size(); i++) {
              
                Patient aktuell = patientenOrdner.get(i);
                
                if (p.getPrio() < aktuell.getPrio()) {
                    patientenOrdner.add(i, p);
                    eingefuegt = true;
                    break;
                }
            }
           
            if (!eingefuegt) {
                patientenOrdner.add(p);
            }
        }
    }

    public Patient getNextPatient() {
        if (patientenOrdner.size() > 0) {
           
            Patient naechster = patientenOrdner.get(0);
            patientenOrdner.remove(0);
            return naechster;
        }
        return null;
    }

    public int getPosition(Patient p) {
        
        for (int i = 0; i < patientenOrdner.size(); i++) {
            if (patientenOrdner.get(i) == p) {
                return i;
            }
        }
        return -1;
    }
}

