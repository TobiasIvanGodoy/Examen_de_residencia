package aed;

public class Estudiante implements Comparable<Estudiante>{
    private Integer id;
    private int[] examen;
    private double puntaje;
    private Integer cantRespuestas;
    private Boolean entrego;
    private Boolean sospechoso;

    public Estudiante(int idA, int longEx){                                                 //O(R)
        id = idA;
        examen = new int[longEx];                                                       
        puntaje = 0;
        cantRespuestas = 0;
        entrego = false;
        sospechoso = false;
        for (int i = 0; i < longEx; i++){                                                   //O(R)
            examen[i] = -1;
        }
    }

    public int id(){                                                                        //O(1)
        return id;
    }

    public int[] examen(){                                                                  //O(1)
        return examen;
    }

    public double puntaje(){                                                                //O(1)
        return puntaje;
    }

    public Integer cantRespondidas(){                                                       //O(1)
        return cantRespuestas;
    }

    public Boolean entrego(){                                                               //O(1)
        return entrego;
    }

    public Boolean sospecha(){                                                              //O(1)
        return sospechoso;
    }

    public void responder(int pregunta, int respuesta) {                                   //O(R)
        if (examen[pregunta] == -1){
            cantRespuestas++;
        }
        examen[pregunta] = respuesta;
    }

    public void copiarDW (int[] examenDW, double puntajeDW){                                //O(R)
        for (int i = 0; i < examenDW.length; i++){
            responder(i, examenDW[i]);
        }
        puntaje = Math.floor(puntajeDW);
    }

    public void aumentarPuntaje(){                                                          //O(1)
        double preguntas = examen.length;
         puntaje = ((puntaje*preguntas/100.0)+1.0) * 100.0/(preguntas);
    }

    public void nuevoPuntaje(int nuevo){                                                    //O(1)
        puntaje = nuevo;
    }

    public void entregar(){                                                                 //O(1)
        entrego = true;
    }

    public void esSospechoso(){                                                             //O(1)
        sospechoso = true;
    }

    @Override
    public int compareTo(Estudiante est2){                                                  //O(1)
        if (id == est2.id()) return 0;
        if (this.entrego == true && est2.entrego() == true) {
            return aux_compare(this,est2);
        }
        else if (this.entrego == true){
            return 1;
        }
        else if (est2.entrego == true){
            return -1;
        }
        else{
            return aux_compare(this,est2);
        }
    }

    private int aux_compare(Estudiante est1, Estudiante est2){                              //O(1) operacioness aritmeticas y comparaciones
        if (est1.puntaje > est2.puntaje()){
            return 1;
        }
        else if (est2.puntaje() > est1.puntaje){
            return -1;
        }
        else {
            if (est1.id > est2.id()){
                return 1;
            }
            else{
                return -1;
            }
        }
    }

    @Override
    public String toString(){                                                              //O(1)
        return id.toString();
    }
}
