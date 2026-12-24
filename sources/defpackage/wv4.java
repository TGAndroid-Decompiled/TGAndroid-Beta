package defpackage;
public final class wv4 extends y13 {
    public sv4 a;
    public Object b;
    public int c;
    public final sv4 d;
    public Object e;

    public wv4(sv4 sv4Var, x13 x13Var) {
        super(x13Var);
        this.d = sv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
