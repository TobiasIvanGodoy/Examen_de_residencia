package aed;

public class NotaFinal implements Comparable<NotaFinal> {
    public double _nota;
    public int _id;

    public NotaFinal(double nota, int id){                                                              //O(1)
        _nota = nota;
        _id = id;
    }

    public int compareTo(NotaFinal otra){                                                               //O(1)
        if (otra._id != this._id){
            return this._id - otra._id;
        }
        return Double.compare(this._nota, otra._nota);
    }

    public int id(){                                                                                    //O(1)
        return _id;
    }
    public double nota(){                                                                               //O(1)
        return _nota;
    }
    @Override
    public boolean equals(Object otra){                                                                 //O(1)
        boolean esNull = (otra == null);
        if (esNull) {
            return false;
        } 
        boolean claseDistinta = otra.getClass() != this.getClass();
        if (claseDistinta) {
            return false;
        }
        NotaFinal otraNota = (NotaFinal) otra;
        return ((otraNota.id() == _id) && otraNota.nota() == _nota);
    }
}
