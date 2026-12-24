package defpackage;
public final class wk9 extends oz2 {
    public or7 a;
    public Object b;
    public final xk9 c;
    public int d;

    public wk9(xk9 xk9Var, oz2 oz2Var) {
        super(oz2Var);
        this.c = xk9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
