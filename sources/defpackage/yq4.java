package defpackage;
public final class yq4 extends rz2 {
    public Object a;
    public int b;
    public final v37 c;
    public vq4 d;

    public yq4(v37 v37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = v37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
