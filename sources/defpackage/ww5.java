package defpackage;
public final class ww5 extends rz2 {
    public Object a;
    public Object b;
    public final uuf c;
    public int d;

    public ww5(uuf uufVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = uufVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
