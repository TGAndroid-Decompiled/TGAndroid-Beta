package defpackage;

import android.util.Pair;
public final class z17 implements Runnable {
    public final byte a;
    public final c27 b;
    public final Pair c;
    public final hv6 d;

    public z17(c27 c27Var, Pair pair, hv6 hv6Var, byte b) {
        this.a = b;
        this.b = c27Var;
        this.c = pair;
        this.d = hv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hv6 hv6Var = this.d;
        Pair pair = this.c;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                mb3 mb3Var = c27Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                s17 s17Var = (s17) pair.second;
                s17Var.getClass();
                mb3Var.k(intValue, s17Var, hv6Var);
                return;
            default:
                c27Var.b.i.j(((Integer) pair.first).intValue(), (s17) pair.second, hv6Var);
                return;
        }
    }
}
