package defpackage;
public final class yfa extends ey2 {
    public Object a;
    public final zfa b;
    public int c;

    public yfa(zfa zfaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = zfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
