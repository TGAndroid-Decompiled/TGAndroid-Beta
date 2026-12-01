package defpackage;
public final class xo4 extends ey2 {
    public yo4 a;
    public Object b;
    public Object c;
    public final yo4 d;
    public int e;

    public xo4(yo4 yo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = yo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
