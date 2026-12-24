package defpackage;
public final class xl4 extends y13 {
    public yl4 a;
    public Object b;
    public Object c;
    public jm4 d;
    public Object e;
    public final yl4 f;
    public int h;

    public xl4(yl4 yl4Var, y13 y13Var) {
        super(y13Var);
        this.f = yl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
