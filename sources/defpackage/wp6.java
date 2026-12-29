package defpackage;

import java.util.HashMap;
public final class wp6 extends w4g {
    public final HashMap l;
    public final HashMap m;

    public wp6(ri0 ri0Var) {
        super(new nt6(ri0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        return this.k.c(h77Var, cl2Var, j);
    }

    @Override
    public final dqe h() {
        return new vp6(((nt6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(m17 m17Var) {
        this.k.o(m17Var);
        h77 h77Var = (h77) this.m.remove(m17Var);
        if (h77Var != null) {
            this.l.remove(h77Var);
        }
    }

    @Override
    public final h77 z(h77 h77Var) {
        return h77Var;
    }
}
