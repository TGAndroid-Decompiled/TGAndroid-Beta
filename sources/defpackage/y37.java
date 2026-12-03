package defpackage;

import android.util.Pair;
public final class y37 implements Runnable {
    public final byte a;
    public final b47 b;
    public final Pair c;
    public final fx6 d;

    public y37(b47 b47Var, Pair pair, fx6 fx6Var, byte b) {
        this.a = b;
        this.b = b47Var;
        this.c = pair;
        this.d = fx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fx6 fx6Var = this.d;
        Pair pair = this.c;
        b47 b47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = b47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                r37 r37Var = (r37) pair.second;
                r37Var.getClass();
                dc3Var.k(intValue, r37Var, fx6Var);
                return;
            default:
                b47Var.b.i.j(((Integer) pair.first).intValue(), (r37) pair.second, fx6Var);
                return;
        }
    }
}
