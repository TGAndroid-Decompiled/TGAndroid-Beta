package defpackage;
public final class zd4 extends jx2 {
    public ae4 a;
    public Object b;
    public Object c;
    public le4 d;
    public Object e;
    public final ae4 f;
    public int h;

    public zd4(ae4 ae4Var, jx2 jx2Var) {
        super(jx2Var);
        this.f = ae4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
