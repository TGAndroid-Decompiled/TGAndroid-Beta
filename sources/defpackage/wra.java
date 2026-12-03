package defpackage;
public final class wra extends xy2 {
    public Object a;
    public yn7 b;
    public Object c;
    public final zra d;
    public int e;

    public wra(zra zraVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = zraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
