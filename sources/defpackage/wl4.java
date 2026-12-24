package defpackage;
public final class wl4 extends y13 {
    public yl4 a;
    public el4 b;
    public boolean c;
    public Object d;
    public final yl4 e;
    public int f;

    public wl4(yl4 yl4Var, y13 y13Var) {
        super(y13Var);
        this.e = yl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
