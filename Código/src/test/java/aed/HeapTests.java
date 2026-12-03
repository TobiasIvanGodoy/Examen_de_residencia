package aed;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


class HeapTests {
    Heap<Estudiante> heapTester = new Heap<>();
    Estudiante est0 = new Estudiante(0, 3);
    Estudiante est1 = new Estudiante(1, 3);
    Estudiante est2 = new Estudiante(2, 3);
    Estudiante est3 = new Estudiante(3, 3);
    Estudiante est4 = new Estudiante(4, 3);
    Estudiante est5 = new Estudiante(5, 3);
    Estudiante est6 = new Estudiante(6, 3);
    Estudiante est7 = new Estudiante(7, 3);
    Estudiante est8 = new Estudiante(8, 3);

    @Test
    void nuevo_heap(){
        assertEquals("[]",heapTester.toString());
    }

    @Test
    void desencolar_vacio(){
        assertEquals(null,heapTester.desencolar());
        assertEquals("[]",heapTester.toString());
    }

    @Test
    void agregar_y_desencolar_todo(){
        heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        heapTester.encolar(est4);

        assertEquals("[0, 1, 2, 3, 4]", heapTester.toString());

        assertEquals(est0.toString(), heapTester.desencolar().toString());
        assertEquals(est1.toString(), heapTester.desencolar().toString());
        assertEquals(est2.toString(), heapTester.desencolar().toString());
        assertEquals(est3.toString(), heapTester.desencolar().toString());
        assertEquals(est4.toString(), heapTester.desencolar().toString());

        assertEquals("[]",heapTester.toString());
    }

    @Test
    void primero_a_ultimo_por_puntaje(){
        Handle<Estudiante> handle0 = heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        heapTester.encolar(est4);

        est0.aumentarPuntaje();

        handle0.reordenar();

        assertEquals("[1, 3, 2, 0, 4]", heapTester.toString());
    }

    @Test
    void primero_a_ultimo_por_entrega(){
        Handle<Estudiante> handle0 = heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        heapTester.encolar(est4);

        est0.entregar();

        handle0.reordenar();

        assertEquals("[1, 3, 2, 0, 4]", heapTester.toString());
    }

    @Test
    void ultimo_a_primero(){
        heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        Handle<Estudiante> handle4 = heapTester.encolar(est4);

        est4.nuevoPuntaje(-1);

        handle4.reordenar();

        assertEquals("[4, 0, 2, 3, 1]", heapTester.toString());

    }
    
    @Test
    void primero_queda_primero(){
        Handle<Estudiante> handle0 = heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        heapTester.encolar(est4);

        est0.nuevoPuntaje(-1);

        handle0.reordenar();

        assertEquals("[0, 1, 2, 3, 4]", heapTester.toString());
    }
    
    @Test
    void ultimo_queda_ultimo(){
        heapTester.encolar(est0);
        heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        Handle<Estudiante> handle4 = heapTester.encolar(est4);

        est4.entregar();

        handle4.reordenar();

        assertEquals("[0, 1, 2, 3, 4]", heapTester.toString());
    }
    
    @Test
    void subir_y_bajar_elementos_del_medio(){
        heapTester.encolar(est0);
        heapTester.encolar(est1);
        Handle<Estudiante> handle2 = heapTester.encolar(est2);
        Handle<Estudiante> handle3 = heapTester.encolar(est3);
        Handle<Estudiante> handle4 = heapTester.encolar(est4);
        heapTester.encolar(est5);
        heapTester.encolar(est6);
        heapTester.encolar(est7);
        heapTester.encolar(est8);

        est2.entregar();
        handle2.reordenar();
        assertEquals("[0, 1, 5, 3, 4, 2, 6, 7, 8]", heapTester.toString());



        est3.aumentarPuntaje();
        handle3.reordenar();
        assertEquals("[0, 1, 5, 7, 4, 2, 6, 3, 8]", heapTester.toString());

        est0.nuevoPuntaje(-1);
        est4.nuevoPuntaje(-1);
        handle4.reordenar();
        assertEquals("[0, 4, 5, 7, 1, 2, 6, 3, 8]", heapTester.toString());

    }

    @Test
    void elemento_del_medio_queda_igual(){
        heapTester.encolar(est0);
        Handle<Estudiante> handle1 = heapTester.encolar(est1);
        heapTester.encolar(est2);
        heapTester.encolar(est3);
        heapTester.encolar(est4);

        est3.entregar();
        est4.entregar();
        est1.aumentarPuntaje();

        handle1.reordenar();

        assertEquals("[0, 1, 2, 3, 4]", heapTester.toString());
    }

    @Test
    void bajar_con_un_solo_hijo(){
        Handle<Estudiante> handle0 = heapTester.encolar(est0);
        heapTester.encolar(est1);

        est0.entregar();
        handle0.reordenar();
        assertEquals("[1, 0]", heapTester.toString());
    }
}
