package defpackage;
public final class yd4 extends jx2 {
    public ae4 a;
    public hd4 b;
    public boolean c;
    public Object d;
    public final ae4 e;
    public int f;

    public yd4(ae4 ae4Var, jx2 jx2Var) {
        super(jx2Var);
        this.e = ae4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
