package defpackage;
public final class wja extends hz2 {
    public Object a;
    public final xja b;
    public int c;

    public wja(xja xjaVar, hz2 hz2Var) {
        super(hz2Var);
        this.b = xjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
