package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class w83 extends yy2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final jqf d;
    public int e;

    public w83(jqf jqfVar, yy2 yy2Var) {
        super(yy2Var);
        this.d = jqfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.P(null, null, this);
    }
}
