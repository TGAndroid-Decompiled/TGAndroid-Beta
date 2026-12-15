package defpackage;
public final class yw5 extends rz2 {
    public Object a;
    public Object b;
    public final wuf c;
    public int d;

    public yw5(wuf wufVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = wufVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
