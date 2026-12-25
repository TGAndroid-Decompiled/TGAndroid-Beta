package defpackage;
public final class y26 extends w13 {
    public Object a;
    public Object b;
    public final h5g c;
    public int d;

    public y26(h5g h5gVar, w13 w13Var) {
        super(w13Var);
        this.c = h5gVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
