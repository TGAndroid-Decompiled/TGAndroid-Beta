package defpackage;
public final class zq4 extends rz2 {
    public vq4 a;
    public Object b;
    public int c;
    public final vq4 d;
    public Object e;

    public zq4(vq4 vq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = vq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
