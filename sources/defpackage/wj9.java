package defpackage;
public final class wj9 extends xy2 {
    public tr7 a;
    public Object b;
    public final xj9 c;
    public int d;

    public wj9(xj9 xj9Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = xj9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
