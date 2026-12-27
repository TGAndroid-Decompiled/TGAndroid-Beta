package defpackage;
public final class zc3 extends q13 {
    public Object a;
    public ld3 b;
    public gu2 c;
    public Object d;
    public final ld3 e;
    public int f;

    public zc3(ld3 ld3Var, q13 q13Var) {
        super(q13Var);
        this.e = ld3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
