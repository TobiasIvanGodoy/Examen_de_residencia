package aed;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PropiosTests {
    Edr edr;
    int d_aula;
    int cant_alumnos;
    int[] solucion;

    @BeforeEach
    void setUp(){
        d_aula = 5;
        cant_alumnos = 4;
        solucion = new int[]{0,1,2,3,4,5,6,7,8,9};

        edr = new Edr(d_aula, cant_alumnos, solucion);

    //     [Pizarra]
    //| 0 |  | 1 |  | 2 |
    //| 3 |  |   |  |   |
    //|  |   |   |  |   |
    //|  |   |   |  |   |
    //|  |   |   |  |   |
    }

    @Test
    void inicio_con_examenes_vacios_y_sin_copiones(){

        edr.entregar(0);
        edr.entregar(1);
        edr.entregar(2);
        edr.entregar(3);

        double[] notas = edr.notas();
        double[] notas_esperadas = {0.0, 0.0, 0.0, 0.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

        int[] copiones = edr.chequearCopias();
        int[] copiones_esperados = new int[]{}; //sin copiones
        assertTrue(Arrays.equals(copiones, copiones_esperados));

        NotaFinal[] notas_finales = edr.corregir();
        NotaFinal[] notas_finales_esperadas = new NotaFinal[]{
            new NotaFinal(0.0, 3),
            new NotaFinal(0.0, 2),
            new NotaFinal(0.0, 1),
            new NotaFinal(0.0, 0)
        };

        assertTrue(Arrays.equals(notas_finales_esperadas, notas_finales));

    }


    @ Test
    void examen_muy_largo_copia_primera_respuesta_posible(){
        //evita que se elija al azar la pregunta a copiar
        int[] solucionLarga = new int[60];
        solucionLarga[2] = 2; // el resto son 0

        
        Edr edrLargo = new Edr(5, 4, solucionLarga);
        
        // Estudiante 0 responde 1 y 0 mal y bien la preg 2
        edrLargo.resolver(0, 0, 4);
        edrLargo.resolver(0, 1, 8);
        edrLargo.resolver(0, 2, 2);
        
        // Estudiante 3 responde 2 mal y se copia una
        edrLargo.resolver(3, 0, 7);
        edrLargo.resolver(3, 1, 6); 
        edrLargo.copiarse(3);//se tiene que copiar la que corresponde
        
        double[] notas = edrLargo.notas();
        double[] notas_esperadas = {1.0, 0.0, 0.0, 1.0};//dan 1.666 que se redondean a 1
        
        assertTrue(Arrays.equals(notas_esperadas, notas));
    }  
    
    @ Test
    void no_se_copia_del_de_atrás(){
        //mejor candidato el que tiene atrás, pero no debería ser candidato.
        int[] solucionLarga = new int[10]; // la respuesta es 0 para todas.
        
        Edr aulaChica = new Edr(5, 9, solucionLarga);
        
        // El estudiante 1,3, y 5 resuelven una pregunta.
        aulaChica.resolver(1, 0, 1);
        aulaChica.resolver(3, 1, 1);
        aulaChica.resolver(5, 2, 0);

        // El estudiante 7 resuelve 2 preguntas mal.

        aulaChica.resolver(7, 1, 1);
        aulaChica.resolver(7, 0, 1);

        // El estudiante 4 se quiere copiar. 
        aulaChica.copiarse(4); //se tiene que copiar del 5.
        
        double[] notas = aulaChica.notas();
        double[] notas_esperadas = {0.0, 0.0, 0.0, 0.0, 10.0, 10.0, 0.0, 0.0, 0.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));
    }  
     
    @Test
    void  copiarse_varias_veces_del_mismo_vecino(){

        edr.resolver(0, 0, 0);
        edr.resolver(0, 1, 1);
        edr.resolver(0, 2, 2);
        edr.resolver(0, 3, 3);
        edr.resolver(0, 3, 3);

        edr.copiarse(3);
        edr.copiarse(3);
        edr.copiarse(3);
        
        NotaFinal[] notas = edr.corregir();

        assertEquals(30.0, notas[1]._nota);
        assertEquals(50.0, notas[0]._nota);

    }

    @Test
    void no_se_puede_copiar_de_alguien_que_ya_entrego(){


        edr.resolver(0,0,7);//mal
        edr.resolver(0,1,7);//mal
        edr.resolver(0,2,7);//mal
        edr.resolver(0,3,7);//mal
        edr.entregar(0);

        edr.resolver(2,0,0);//bien
        
        edr.copiarse(1);

        double[] notas = edr.notas();
        double[] notas_esperadas = {0.0, 10.0, 10.0, 0.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));


    }

    @Test 
    void copia_de_estudiante_con_mas_respuestas_copiables(){

        edr.resolver(0,0,0);
        edr.resolver(0,1,1);
        edr.resolver(0,2,2);
        edr.resolver(0,3,3);
        edr.resolver(0,4,4);
        edr.resolver(0,5,7);//mal

        edr.resolver(2,5,5);//bien
        edr.resolver(2,6,6);//bien

        edr.resolver(1,0,0);
        edr.resolver(1,1,1);
        edr.resolver(1,2,2);
        edr.resolver(1,3,3);
        edr.resolver(1,4,4);


        edr.copiarse(1);//se copia la resp correcta de est 2 ej. 5

        double[] notas = edr.notas();
        double[] notas_esperadas = {50.0, 60.0, 20.0, 0.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

        edr.resolver(0,6,7);//mal
        edr.copiarse(1);//se copia la resp correcta de est 2 ej. 6
                                    //gana est 2 por id mayor

        notas = edr.notas();
        notas_esperadas[1] = 70.0; // [50.0, 70.0, 20.0, 0.0]
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

        NotaFinal[] notas_finales = edr.corregir();
        NotaFinal[] notas_finales_esperadas = new NotaFinal[]{
            new NotaFinal(70.0, 1),
            new NotaFinal(50.0, 0),
            new NotaFinal(20.0, 2),
            new NotaFinal( 0.0, 3)
        };

        assertTrue(Arrays.equals(notas_finales_esperadas, notas_finales));        

    }

    @Test
    void estudiante_en_izquirda_no_copia_de_est_menos_uno(){
            //     [Pizarra]
            //| 0 |  | 1 |  | 2 |
            //| 3 |  |   |  |   |
            //|  |   |   |  |   |
            //|  |   |   |  |   |
            //|  |   |   |  |   |

        edr.resolver(0,0,0);//bien
        
        edr.resolver(2,0,5);//mal
        edr.resolver(2,1,5);//mal

        edr.copiarse(3);

        double[] notas = edr.notas();
        double[] notas_esperadas = {10.0, 0.0, 0.0, 10.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

    }

    @Test
    void estudiante_en_izquirda_no_copia_de_est_mas_uno(){
            //     [Pizarra]
            //| 0 |  | 1 |  | 2 |
            //| 3 |  |   |  |   |
            //|  |   |   |  |   |
            //|  |   |   |  |   |
            //|  |   |   |  |   |

        edr.resolver(1,0,0);//bien
        
        edr.resolver(3,0,5);//mal
        edr.resolver(3,1,5);//mal

        edr.copiarse(2);

        double[] notas = edr.notas();
        double[] notas_esperadas = {0.0, 10.0, 10.0, 0.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

    }


    @Test
    void varios_puntajes_largo_examen_8(){

        solucion = new int[]{0,1,2,3,4,5,6,7};
        Edr edr = new Edr(d_aula, cant_alumnos, solucion);

        edr.resolver(0,0,0);

        edr.resolver(1,0,0);
        edr.resolver(1,1,1);

        edr.resolver(2,0,0);
        edr.resolver(2,1,1);
        edr.resolver(2,2,2);

        edr.resolver(3,0,0);
        edr.resolver(3,1,1);
        edr.resolver(3,2,2);
        edr.resolver(3,3,3);
        edr.resolver(3,4,4);
        edr.resolver(3,5,5);
        edr.resolver(3,6,6);
        edr.resolver(3,7,7);


        double[] notas = edr.notas();
        double[] notas_esperadas = {12.0, 25.0, 37.0, 100.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

        NotaFinal[] notas_finales = edr.corregir();
        NotaFinal[] notas_finales_esperadas = new NotaFinal[]{
            new NotaFinal(100.0, 3),
            new NotaFinal(37.0, 2),
            new NotaFinal(25.0, 1),
            new NotaFinal( 12.0, 0)
        };

        assertTrue(Arrays.equals(notas_finales_esperadas, notas_finales));
    }

    @Test
    void varios_puntajes_largo_examen_10(){

        edr.resolver(0,0,0);

        edr.resolver(1,0,0);
        edr.resolver(1,1,1);

        edr.resolver(2,0,0);
        edr.resolver(2,1,1);
        edr.resolver(2,2,2);

        edr.resolver(3,0,0);
        edr.resolver(3,1,1);
        edr.resolver(3,2,2);
        edr.resolver(3,3,3);
        edr.resolver(3,4,4);
        edr.resolver(3,5,5);
        edr.resolver(3,6,6);
        edr.resolver(3,7,7);
        edr.resolver(3,8,8);
        edr.resolver(3,9,9);

        double[] notas = edr.notas();
        double[] notas_esperadas = {10.0, 20.0, 30.0, 100.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));

        NotaFinal[] notas_finales = edr.corregir();
        NotaFinal[] notas_finales_esperadas = new NotaFinal[]{
            new NotaFinal(100.0, 3),
            new NotaFinal(30.0, 2),
            new NotaFinal(20.0, 1),
            new NotaFinal( 10.0, 0)
        };

        assertTrue(Arrays.equals(notas_finales_esperadas, notas_finales));
    }
    @Test
    void varios_puntajes_largo_examen_15(){
        
        solucion = new int[]{0,1,2,3,4,5,6,7,8,9,10,11,12,13,14};
        Edr edr = new Edr(d_aula, cant_alumnos, solucion);

        edr.resolver(0,0,0);

        edr.resolver(1,0,0);
        edr.resolver(1,1,1);

        edr.resolver(2,0,0);
        edr.resolver(2,1,1);
        edr.resolver(2,2,2);

        edr.resolver(3,0,0);
        edr.resolver(3,1,1);
        edr.resolver(3,2,2);
        edr.resolver(3,3,3);
        edr.resolver(3,4,4);
        edr.resolver(3,5,5);
        edr.resolver(3,6,6);
        edr.resolver(3,7,7);
        edr.resolver(3,8,8);
        edr.resolver(3,9,9);
        edr.resolver(3,10,10);
        edr.resolver(3,11,11);
        edr.resolver(3,12,12);
        edr.resolver(3,13,13);
        edr.resolver(3,14,14);

        double[] notas = edr.notas();
        double[] notas_esperadas = {6.0, 13.0, 20.0, 100.0};
        
        assertTrue(Arrays.equals(notas_esperadas, notas));



    }

}


