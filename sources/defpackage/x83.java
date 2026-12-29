package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class x83 extends xy2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final d8i d;
    public int e;

    public x83(d8i d8iVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = d8iVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, null, this);
    }
}
