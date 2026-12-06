package defpackage;
public final class wp4 extends cz2 {
    public Object a;
    public int b;
    public final xp4 c;
    public xp4 d;
    public rp4 e;
    public iz9 f;

    public wp4(xp4 xp4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = xp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
