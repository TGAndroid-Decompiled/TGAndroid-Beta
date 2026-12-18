package defpackage;
public final class zb3 extends w03 {
    public Object a;
    public int b;
    public final ac3 c;

    public zb3(ac3 ac3Var, v03 v03Var) {
        super(v03Var);
        this.c = ac3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
