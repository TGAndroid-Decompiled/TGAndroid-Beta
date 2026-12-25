package defpackage;

import android.util.Pair;
public final class yc7 implements Runnable {
    public final byte a;
    public final ad7 b;
    public final Pair c;
    public final on6 d;
    public final h67 e;

    public yc7(ad7 ad7Var, Pair pair, on6 on6Var, h67 h67Var, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
        this.d = on6Var;
        this.e = h67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h67 h67Var = this.e;
        on6 on6Var = this.d;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                ad7Var.b.i.t(((Integer) pair.first).intValue(), (qc7) pair.second, on6Var, h67Var);
                return;
            default:
                ad7Var.b.i.v(((Integer) pair.first).intValue(), (qc7) pair.second, on6Var, h67Var);
                return;
        }
    }
}
