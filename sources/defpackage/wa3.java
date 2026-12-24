package defpackage;
public final class wa3 extends oz2 {
    public eb3 a;
    public acb b;
    public boolean c;
    public Object d;
    public final eb3 e;
    public int f;

    public wa3(eb3 eb3Var, nz2 nz2Var) {
        super(nz2Var);
        this.e = eb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
