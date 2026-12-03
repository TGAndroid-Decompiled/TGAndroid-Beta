package defpackage;
public final class y93 extends yy2 {
    public Object a;
    public int b;
    public final z93 c;

    public y93(z93 z93Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = z93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
