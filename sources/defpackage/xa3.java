package defpackage;
public final class xa3 extends rz2 {
    public Object a;
    public jb3 b;
    public gs2 c;
    public Object d;
    public final jb3 e;
    public int f;

    public xa3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = jb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
