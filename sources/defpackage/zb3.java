package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class zb3 extends w13 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final jxe d;
    public int e;

    public zb3(jxe jxeVar, w13 w13Var) {
        super(w13Var);
        this.d = jxeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.p(null, null, this);
    }
}
