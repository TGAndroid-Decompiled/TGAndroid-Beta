package defpackage;
public final class wn4 extends gy2 {
    public Object a;
    public int b;
    public final nz6 c;
    public nz6 d;
    public qn4 e;

    public wn4(nz6 nz6Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = nz6Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
