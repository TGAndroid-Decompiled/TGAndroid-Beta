package defpackage;
public final class x93 extends xy2 {
    public Object a;
    public int b;
    public final y93 c;

    public x93(y93 y93Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = y93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
