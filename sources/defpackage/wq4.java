package defpackage;
public final class wq4 extends oz2 {
    public Object a;
    public int b;
    public final xq4 c;
    public tq4 d;

    public wq4(xq4 xq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = xq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
