package aed; 
import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {
    private ArrayList<T> heap;
    private ArrayList<HandleHeap> listaHandles;


    private class HandleHeap implements Handle<T> {
        private T elemento;
        private int posicionDelHandle;

        public HandleHeap(T e, int pos){                                                                   //O(1)
            elemento = e;
            posicionDelHandle = pos;
        }

        public T valor(){                                                                                  //O(1)
            return elemento;
        }

        public void reordenar(){                                                                            //llama a heapify que es O(log E) 
            heapify(posicionDelHandle);
        }

        private void cambiarPosicion(int nueva){                                                            //O(1)
            posicionDelHandle = nueva;
        }
    }


    public Heap(){                                                                                                  //O(1)
        heap = new ArrayList<>();                                                                                   
        listaHandles = new ArrayList<>();
    }
    
    public HandleHeap encolar(T elemento){                                                                        //O(log E)
        heap.add(elemento);             
        HandleHeap handle = new HandleHeap(elemento, heap.size()-1);                                                //O(1)
        listaHandles.add(handle);
        heapify(heap.size()-1);                                                                                     //O(log E)
        return handle;
    }
    
    public T desencolar(){                                                                                 //O(log E)
        T desencolado = null;
        if (!heap.isEmpty()){
            desencolado = heap.get(0);
            heap.set(0, heap.get(heap.size()-1));
            heap.remove(heap.size()-1);
            heapify(0);                                                                                   //O(log E)
            listaHandles.remove(0);    
        }
        return desencolado;
    }
    
    private void heapify(int posicion){           //O(log E), no se itera más veces que la altura, la cual es logarítmica respecto a la cantidad de estudiantes 
        if (heap.size() > 1){
            if (comparar(posicion, padre(posicion)) < 0){ 
                while (comparar(posicion,padre(posicion)) < 0){                                                     //O(log E)
                    cambio(posicion, this.padre(posicion));
                    posicion = (posicion - 1) / 2;
                }
                return;
            }
            
            int posActual = posicion;
            while (hijoIzquierdo(posActual) < heap.size()) {                                                        //O(log E)
                int izq = hijoIzquierdo(posActual);
                int der = hijoDerecho(posActual);
                
                if (der < heap.size()){
                    if (comparar(posActual, izq) < 0 && comparar(posActual,der) < 0)return; 
                    else if (comparar(izq, der) > 0){
                        cambio(der, posActual);
                        posActual = der;
                    }
                    else {
                        cambio(izq, posActual);
                        posActual = izq;
                    }
                }
                
                else if (der == heap.size()){ 
                    if (comparar (posActual, izq) > 0){
                        cambio(izq, posActual);
                    }
                    return;
                }
            }
        }
    }
    
    private int padre(int pos){                                                                                     //O(1)
        return (pos - 1) / 2;
    }
    
    private int hijoIzquierdo(int pos){                                                                             //O(1)
        return pos * 2 + 1;
    }
    
    private int hijoDerecho(int pos){                                                                               //O(1)
        return pos * 2 + 2;
    }

    private int comparar(int i, int j){                                                                             //O(1)
        return heap.get(i).compareTo(heap.get(j));
        
    }

    private void cambio(int hijoPos, int padrePos){                                                             //O(1) son 8 asignaciones 
        T hijoObj = heap.get(hijoPos);
        T padreObj = heap.get(padrePos);
        HandleHeap hijoHandle = listaHandles.get(hijoPos);
        HandleHeap padreHandle = listaHandles.get(padrePos);

        heap.set(padrePos, hijoObj);
        heap.set(hijoPos, padreObj);
        hijoHandle.cambiarPosicion(padrePos);
        padreHandle.cambiarPosicion(hijoPos);

        listaHandles.set(padrePos, hijoHandle);
        listaHandles.set(hijoPos, padreHandle);
    }

    
    public int largo(){                                                                                             //O(1)
        return heap.size();
    }

    @Override
    public String toString(){                                                                                       //O(1)
        return heap.toString();
    }

}
