package defpackage;
public final class wqa extends cz2 {
    public xqa a;
    public Object b;
    public final xqa c;
    public int d;

    public wqa(xqa xqaVar, cz2 cz2Var) {
        super(cz2Var);
        this.c = xqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
