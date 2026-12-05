package defpackage;
public final class zp4 extends xy2 {
    public aq4 a;
    public Object b;
    public Object c;
    public final aq4 d;
    public int e;

    public zp4(aq4 aq4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = aq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
