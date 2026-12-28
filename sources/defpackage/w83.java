package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class w83 extends vy2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final k4i d;
    public int e;

    public w83(k4i k4iVar, vy2 vy2Var) {
        super(vy2Var);
        this.d = k4iVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, null, this);
    }
}
