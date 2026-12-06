package defpackage;
public final class zg9 extends cz2 {
    public qo7 a;
    public Object b;
    public final ah9 c;
    public int d;

    public zg9(ah9 ah9Var, cz2 cz2Var) {
        super(cz2Var);
        this.c = ah9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
