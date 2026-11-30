package defpackage;
public final class yn4 extends lx2 {
    public zn4 a;
    public Object b;
    public final zn4 c;
    public int d;

    public yn4(zn4 zn4Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = zn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
