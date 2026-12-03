package defpackage;
public final class zm7 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final bn7 e;
    public int f;

    public zm7(bn7 bn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = bn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
