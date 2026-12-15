package defpackage;
public final class yq4 extends rz2 {
    public uq4 a;
    public Object b;
    public int c;
    public final uq4 d;
    public Object e;

    public yq4(uq4 uq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = uq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
