package defpackage;
public final class ze4 extends ey2 {
    public bf4 a;
    public ie4 b;
    public boolean c;
    public Object d;
    public final bf4 e;
    public int f;

    public ze4(bf4 bf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = bf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
