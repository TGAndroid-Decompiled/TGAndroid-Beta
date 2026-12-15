package defpackage;
public final class ya3 extends rz2 {
    public jb3 a;
    public kq7 b;
    public Object c;
    public final jb3 d;
    public int e;

    public ya3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = jb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
