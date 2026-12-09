package defpackage;
public final class zv5 extends hz2 {
    public Object a;
    public Object b;
    public final xsf c;
    public int d;

    public zv5(xsf xsfVar, hz2 hz2Var) {
        super(hz2Var);
        this.c = xsfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.z(null, this);
    }
}
