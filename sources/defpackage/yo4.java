package defpackage;
public final class yo4 extends ey2 {
    public Object a;
    public int b;
    public final zo4 c;
    public vo4 d;

    public yo4(zo4 zo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = zo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
