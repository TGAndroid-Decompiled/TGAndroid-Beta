package defpackage;
public final class xja extends xy2 {
    public Object a;
    public final yja b;
    public int c;

    public xja(yja yjaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = yjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
