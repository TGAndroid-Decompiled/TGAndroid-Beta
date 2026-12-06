package defpackage;
public final class vu5 extends cz2 {
    public Object a;
    public Object b;
    public final esf c;
    public int d;

    public vu5(esf esfVar, cz2 cz2Var) {
        super(cz2Var);
        this.c = esfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
