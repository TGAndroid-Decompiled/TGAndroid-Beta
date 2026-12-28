package defpackage;
public final class wh4 extends vy2 {
    public yh4 a;
    public eh4 b;
    public boolean c;
    public Object d;
    public final yh4 e;
    public int f;

    public wh4(yh4 yh4Var, vy2 vy2Var) {
        super(vy2Var);
        this.e = yh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
