package defpackage;
public final class vw5 extends rz2 {
    public Object a;
    public Object b;
    public final suf c;
    public int d;

    public vw5(suf sufVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = sufVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
