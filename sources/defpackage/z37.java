package defpackage;

import android.util.Pair;
public final class z37 implements Runnable {
    public final byte a;
    public final c47 b;
    public final Pair c;
    public final gx6 d;

    public z37(c47 c47Var, Pair pair, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
        this.d = gx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gx6 gx6Var = this.d;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = c47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                s37 s37Var = (s37) pair.second;
                s37Var.getClass();
                dc3Var.k(intValue, s37Var, gx6Var);
                return;
            default:
                c47Var.b.i.j(((Integer) pair.first).intValue(), (s37) pair.second, gx6Var);
                return;
        }
    }
}
