package defpackage;
public final class y93 extends vy2 {
    public Object a;
    public int b;
    public final z93 c;

    public y93(z93 z93Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = z93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
