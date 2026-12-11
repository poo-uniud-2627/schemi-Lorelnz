// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno segnoCorrente = partita.getTurno();
        Segno segnoAvversario = segnoCorrente.altro();
        Mossa prior2 = null;
        Mossa prior3 = null;
        Mossa prior4 = null;

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            Mossa m = new Mossa(rg, cg, r, c);
                            if(vincePartita(partita, m, segnoCorrente)) return m;
                            if(prior2 == null && vinceTrisPiccolo(partita, m, segnoCorrente)) prior2 = m; 
                            if(prior3 == null && vinceTrisPiccolo(partita, m, segnoAvversario)) prior3 = m;
                            if(prior4 == null) prior4 = m; 
                        } 
                    }
                }
            }
        }
        if(prior2 != null) return prior2;
        if(prior3 != null) return prior3;
        if(prior4 != null) return prior4;
        throw new IllegalStateException("Non esistono mosse valide perchè la partita è finita");
    }

    private boolean vinceTrisPiccolo(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno attuale = partita.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if(attuale  != null) {
                    copia.metti(r, c, attuale);
                }
            }
        }
        copia.metti(m.riga(), m.colonna(), segno);
        return copia.tris() == segno;
    }

    private boolean vincePartita(UltimateTris partita, Mossa m, Segno segno) {
        if(!vinceTrisPiccolo(partita, m, segno)) {
            return false;
        }
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno attuale = partita.getVincitore(r, c);
                if(attuale  != null) {
                    copia.metti(r, c, attuale);
                }
            }
        }
        copia.metti(m.rigaGrande(), m.colonnaGrande(), segno);
        return copia.tris() == segno;
    }
}
