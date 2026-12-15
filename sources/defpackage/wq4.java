package defpackage;
public final class wq4 extends rz2 {
    public xq4 a;
    public Object b;
    public Object c;
    public final xq4 d;
    public int e;

    public wq4(xq4 xq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = xq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
