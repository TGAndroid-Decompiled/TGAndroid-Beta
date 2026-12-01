package defpackage;
public final class zo4 extends ey2 {
    public Object a;
    public int b;
    public final ap4 c;
    public wo4 d;

    public zo4(ap4 ap4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = ap4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
