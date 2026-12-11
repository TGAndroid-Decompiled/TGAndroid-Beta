package defpackage;
public final class yp4 extends ez2 {
    public Object a;
    public int b;
    public final zp4 c;
    public Object d;
    public vp4 e;

    public yp4(zp4 zp4Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = zp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
