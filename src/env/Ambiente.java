package env;

import cartago.*;

public class Ambiente extends Artifact {
    boolean[] salas = { false, false };
    int pos = 0;

    void init() {
        defineObsProperty("pos", pos);
        defineObsProperty("sala0_suja", false);
        defineObsProperty("sala1_suja", false);
        execInternalOp("gerarLixo"); 
    }

    @OPERATION
    void direita() {
        if (pos < salas.length - 1) {
            pos++;
            getObsProperty("pos").updateValue(pos);
        }
    }

    @OPERATION
    void esquerda() {
        if (pos > 0) {
            pos--;
            getObsProperty("pos").updateValue(pos);
        }
    }

    @OPERATION
    void limpar() {
        if (salas[pos]) {
            salas[pos] = false;
            if (pos == 0) {
                getObsProperty("sala0_suja").updateValue(false);
            } else {
                getObsProperty("sala1_suja").updateValue(false);
            }
        }
    }

    @INTERNAL_OPERATION
    void gerarLixo() {
        await_time(4000); 

        int salaAleatoria = (int) (Math.random() * salas.length);

        if (Math.random() < 0.7) {
            salas[salaAleatoria] = true;

          
            System.out.println("Trash in " + salaAleatoria);

            if (salaAleatoria == 0) {
                getObsProperty("sala0_suja").updateValue(true);
            } else {
                getObsProperty("sala1_suja").updateValue(true);
            }
        }


        execInternalOp("gerarLixo"); 
    }
}