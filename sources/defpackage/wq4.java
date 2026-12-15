package defpackage;
public final class wq4 extends rz2 {
    public sq4 a;
    public Object b;
    public int c;
    public final sq4 d;
    public Object e;

    public wq4(sq4 sq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = sq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
