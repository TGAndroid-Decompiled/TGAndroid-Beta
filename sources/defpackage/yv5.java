package defpackage;
public final class yv5 extends ez2 {
    public Object a;
    public Object b;
    public final psf c;
    public int d;

    public yv5(psf psfVar, ez2 ez2Var) {
        super(ez2Var);
        this.c = psfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
