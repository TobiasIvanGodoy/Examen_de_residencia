package aed;
import java.util.ArrayList;

public class Edr {
    private ArrayList<Handle<Estudiante>> alumnosPorId;
    private ArrayList<ArrayList<Integer>> cantidadRespuestas;
    private Heap<Estudiante> notaMinima;
    private int[] examenCanonico;
    private Integer dimensionesAula;
    private Integer cantEstudiantes;
    private Integer cantSospechosos;
    private Integer mayorIdAlumno;
    private Integer separacionReal;

    public Edr(int LadoAula, int Cant_estudiantes, int[] ExamenCanonico) {                          //O(E x R)
        cantEstudiantes = Cant_estudiantes;
        dimensionesAula = LadoAula;
        examenCanonico = ExamenCanonico;
        alumnosPorId = new ArrayList<Handle<Estudiante>>();
        notaMinima = new Heap<>();
        for (int i = 0; i < Cant_estudiantes; i++) {                                                //O(E x R)
            Estudiante est = new Estudiante(i, examenCanonico.length);                              //O(R) crea un estudiante con la cantidad de preguntas pertinentes
            alumnosPorId.add(notaMinima.encolar(est));
            mayorIdAlumno = i;
        }
        if (dimensionesAula % 2 == 0) {
            separacionReal = dimensionesAula/2;
        } else {
            separacionReal = (dimensionesAula + 1 )/2; 
        }
        cantSospechosos = 0;
    }

//-------------------------------------------------NOTAS--------------------------------------------------------------------------

    public double[] notas(){                                                                        //O(E)
        double[] listaNotas = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {                                                 //O(E)
            listaNotas[i] = Math.floor(alumnosPorId.get(i).valor().puntaje());
        }
        return listaNotas;
    }

//------------------------------------------------COPIARSE------------------------------------------------------------------------



    public void copiarse(int estudiante) {                                                          //O (R + log(E))
        Estudiante vecino = idVecinoMasRespuestas(estudiante);                                      //O(R)
        Estudiante est = alumnosPorId.get(estudiante).valor();
        int i = 0;
        while (i < examenCanonico.length && (vecino.examen()[i] == -1 || est.examen()[i] != -1)) {
            i = i + 1;
        }
        if (i != examenCanonico.length) {
            est.responder(i, vecino.examen()[i]);
            if (est.examen()[i] == examenCanonico[i]) {
                est.aumentarPuntaje();
            }  
        }
        alumnosPorId.get(estudiante).reordenar();                         //O (log(E))
    }

    public Estudiante idVecinoMasRespuestas(int est) {                                              //O(R)
        int[] vecinos = {est-separacionReal, est-1, est + 1};
        int coincidenciasMaximas = 0;
        Estudiante vecinoCoincidente = null;
        int actual;
        for (int v = 0; v < 3; v++) {
            if (enRango(est, vecinos[v]) == true && alumnosPorId.get(vecinos[v]).valor().entrego() == false) {
                actual = 0;
                for (int pregunta = 0; pregunta < examenCanonico.length; pregunta++) {              //O(R)
                    if (alumnosPorId.get(est).valor().examen()[pregunta] == -1 && alumnosPorId.get(vecinos[v]).valor().examen()[pregunta] != -1) {
                        actual = actual + 1;
                    }
                }
                if (actual >= coincidenciasMaximas) {
                    coincidenciasMaximas = actual;
                    vecinoCoincidente = alumnosPorId.get(vecinos[v]).valor();
                }
            }
        }
        return vecinoCoincidente;
    }

    public boolean enRango(int estudiante, int vecino) {                                            //O(1) operaciones aritmeticas y coparaciones
        boolean res = true;
        if (estudiante % separacionReal == 0 && vecino == estudiante - 1) {
            res = false;
        } else if (estudiante % separacionReal == separacionReal - 1 && vecino == estudiante + 1) { 
            res = false;
        } else if (vecino > mayorIdAlumno) {
            res = false;
        } else if (vecino < 0) {
            res = false;
        }
        return res;
    }
//-----------------------------------------------RESOLVER----------------------------------------------------------------


    public void resolver(int estudiante, int NroEjercicio, int res) {                               //O(log(E))
        Estudiante alumno = alumnosPorId.get(estudiante).valor();
        alumno.responder(NroEjercicio, res);
        if (examenCanonico[NroEjercicio] == res){
            alumno.aumentarPuntaje();
        }
        alumnosPorId.get(estudiante).reordenar();                                                   //O(log(E))
    }



//------------------------------------------------CONSULTAR DARK WEB-------------------------------------------------------

    public void consultarDarkWeb(int n, int[] examenDW){                                            //O(k(R+Log(E)))
        Estudiante[] acceden = new Estudiante[n];
        double puntajeDW = puntajeDW(examenDW, examenCanonico);
        for (int i = 0; i < n; i++){                                                                //O(k)
            Estudiante alumno = notaMinima.desencolar();                                            //O(Log(E))
            alumno.copiarDW(examenDW, puntajeDW);                                                   //O(R)
            acceden[i] = alumno;
        }
        for (int i = 0; i < n; i++){                                                                //O(k(log E))     
            notaMinima.encolar(acceden[i]);
        }
    }

    
    private double puntajeDW(int[] examenDW, int[] examenCanonico){                                 //O(R)
        int rtasCorrectas = 0;
        for(int i = 0; i < examenDW.length;i++){                                                    //O(R)
            if (examenCanonico[i] == examenDW[i]){
                rtasCorrectas++;
            }
        }
        double nota = (rtasCorrectas * 100) / examenDW.length;
        return nota; 
    }

//-------------------------------------------------ENTREGAR-------------------------------------------------------------

    public void entregar(int estudiante) {                                                          //O(logE)
        Estudiante alumno = alumnosPorId.get(estudiante).valor();
        alumno.entregar();
        alumnosPorId.get(estudiante).reordenar();                                                   //O(logE)
    }

//-----------------------------------------------------CORREGIR---------------------------------------------------------

    public NotaFinal[] corregir() {                                                                 //O(E*Log(E))
        ArrayList<NotaFinal> alumnosFinales = new ArrayList<>();
        for (int i = cantEstudiantes-1; i >= 0; i--){                                               //O(E)
            Estudiante alumno = notaMinima.desencolar();                                            //O(log E)
            if (alumno.sospecha() == false){
                NotaFinal nota = new NotaFinal(Math.floor(alumno.puntaje()),alumno.id());
                alumnosFinales.add(nota);
            }
        }
        NotaFinal[] res = new NotaFinal[alumnosFinales.size()];                                     //O(E)
        for (int i = 0; i < alumnosFinales.size(); i++) {                                           //O(E)  
            res[alumnosFinales.size()-1-i] = alumnosFinales.get(i);
        }
        return res;
    }

//-------------------------------------------------------CHEQUEAR COPIAS-------------------------------------------------

    public int[] chequearCopias() {                                                                 //O(E*R)
        cantidadRespuestas = cantRes();                                                             //O(R*E)
        double porcentaje = (cantEstudiantes)*0.25;
        ArrayList<Integer> sospechosos = new ArrayList<>();
        for (int i = 0; i < cantEstudiantes; i++){                                                  //O(E)
            Boolean todasCopiadas = true;
            Estudiante est = alumnosPorId.get(i).valor();
            int largo = est.examen().length;
            if (est.cantRespondidas() == 0){
                todasCopiadas = false;
            }
            else{
                for (int p = 0; p < largo;p++){                                                     //(R)
                    if (est.examen()[p] != -1) {
                        if (cantidadRespuestas.get(p).get(est.examen()[p]) <= porcentaje){
                            todasCopiadas = false;
                            break;
                        }
                    }
                }
            }
            if (todasCopiadas == true) { 
                est.esSospechoso();
                cantSospechosos = cantSospechosos + 1;
                sospechosos.add(i);
            }
        }
        int[] copiones = new int[sospechosos.size()];                                               //O(1)
        for (int i = 0; i < sospechosos.size(); i++ ) {                                             //O(E)
            copiones[i] = sospechosos.get(i);
        }
        return copiones;
    }
    

    private ArrayList<ArrayList<Integer>> cantRes(){                                                //O(R*E)
        ArrayList<ArrayList<Integer>> matriz = new ArrayList<>(examenCanonico.length);
        for (int p = 0; p <examenCanonico.length; p ++) {                                           //O(R)
            ArrayList<Integer> fila = new ArrayList<>(10);
            for (int r = 0; r < 10; r++) {
                fila.add(0);
            }
            matriz.add(fila);

        }
        for(Handle<Estudiante> hEst : alumnosPorId){                                                //O(R*E)
            Estudiante est = hEst.valor();
            for (int p = 0; p < examenCanonico.length; p ++){
                int respuesta = est.examen()[p];
                if (respuesta != -1) {
                    Integer antiguo =  matriz.get(p).get(respuesta);
                    matriz.get(p).set(respuesta,antiguo + 1);
                }
            }
        }
        return matriz;
    }
}
