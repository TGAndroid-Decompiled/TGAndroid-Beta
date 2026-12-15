package defpackage;
public final class yq4 extends rz2 {
    public Object a;
    public int b;
    public final x37 c;
    public vq4 d;

    public yq4(x37 x37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = x37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
