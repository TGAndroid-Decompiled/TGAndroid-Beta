package defpackage;
public final class w74 extends y74 {
    public final gc1 c;
    public final a84 d;

    public w74(a84 a84Var, long j, gc1 gc1Var) {
        super(j);
        this.d = a84Var;
        this.c = gc1Var;
    }

    @Override
    public final void run() {
        this.c.C(this.d);
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
