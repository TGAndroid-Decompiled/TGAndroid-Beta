package defpackage;
public final class yp4 extends cz2 {
    public Object a;
    public int b;
    public final e27 c;
    public e27 d;
    public rp4 e;

    public yp4(e27 e27Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = e27Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
