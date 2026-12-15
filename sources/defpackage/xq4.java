package defpackage;
public final class xq4 extends rz2 {
    public Object a;
    public int b;
    public final u37 c;
    public uq4 d;

    public xq4(u37 u37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = u37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
