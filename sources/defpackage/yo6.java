package defpackage;

import java.util.HashMap;
public final class yo6 extends ked {
    public final HashMap l;
    public final HashMap m;

    public yo6(bi0 bi0Var) {
        super(new fs6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        return this.k.c(a67Var, w37Var, j);
    }

    @Override
    public final j2c h() {
        return new xo6(((fs6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(d07 d07Var) {
        this.k.o(d07Var);
        a67 a67Var = (a67) this.m.remove(d07Var);
        if (a67Var != null) {
            this.l.remove(a67Var);
        }
    }

    @Override
    public final a67 z(a67 a67Var) {
        return a67Var;
    }
}
