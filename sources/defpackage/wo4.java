package defpackage;
public final class wo4 extends ey2 {
    public xo4 a;
    public Object b;
    public Object c;
    public final xo4 d;
    public int e;

    public wo4(xo4 xo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = xo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
