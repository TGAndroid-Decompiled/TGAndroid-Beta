package defpackage;

import java.io.Serializable;
public final class za3 extends oz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public mj9 d;
    public boolean e;
    public int f;
    public Object h;
    public final eb3 n;
    public int r;

    public za3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.n = eb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
