package defpackage;

import android.util.Pair;
public final class z37 implements Runnable {
    public final byte a;
    public final b47 b;
    public final Pair c;
    public final ie6 d;
    public final fx6 e;

    public z37(b47 b47Var, Pair pair, ie6 ie6Var, fx6 fx6Var, byte b) {
        this.a = b;
        this.b = b47Var;
        this.c = pair;
        this.d = ie6Var;
        this.e = fx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fx6 fx6Var = this.e;
        ie6 ie6Var = this.d;
        Pair pair = this.c;
        b47 b47Var = this.b;
        switch (b) {
            case 0:
                b47Var.b.i.s(((Integer) pair.first).intValue(), (r37) pair.second, ie6Var, fx6Var);
                return;
            default:
                b47Var.b.i.u(((Integer) pair.first).intValue(), (r37) pair.second, ie6Var, fx6Var);
                return;
        }
    }
}
