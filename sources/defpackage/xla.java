package defpackage;
public final class xla extends xy2 {
    public Object a;
    public final yla b;
    public int c;

    public xla(yla ylaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = ylaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
