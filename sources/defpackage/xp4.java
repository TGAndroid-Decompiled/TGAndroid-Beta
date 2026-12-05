package defpackage;
public final class xp4 extends xy2 {
    public yp4 a;
    public Object b;
    public final yp4 c;
    public int d;

    public xp4(yp4 yp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = yp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
