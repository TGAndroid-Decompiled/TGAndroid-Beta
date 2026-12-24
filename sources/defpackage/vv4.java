package defpackage;
public final class vv4 extends y13 {
    public Object a;
    public int b;
    public final ct4 c;
    public sv4 d;

    public vv4(ct4 ct4Var, x13 x13Var) {
        super(x13Var);
        this.c = ct4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
