package defpackage;
public final class z93 extends xy2 {
    public Object a;
    public int b;
    public final aa3 c;

    public z93(aa3 aa3Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = aa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
