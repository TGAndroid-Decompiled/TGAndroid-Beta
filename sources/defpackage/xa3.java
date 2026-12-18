package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class xa3 extends w03 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final ewe d;
    public int e;

    public xa3(ewe eweVar, w03 w03Var) {
        super(w03Var);
        this.d = eweVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.l(null, null, this);
    }
}
