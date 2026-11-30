package defpackage;
public final class wn4 extends jx2 {
    public xn4 a;
    public Object b;
    public Object c;
    public final xn4 d;
    public int e;

    public wn4(xn4 xn4Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = xn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
