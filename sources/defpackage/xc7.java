package defpackage;

import android.util.Pair;
public final class xc7 implements Runnable {
    public final byte a;
    public final ad7 b;
    public final Pair c;
    public final h67 d;

    public xc7(ad7 ad7Var, Pair pair, h67 h67Var, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
        this.d = h67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h67 h67Var = this.d;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                lf3 lf3Var = ad7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                qc7 qc7Var = (qc7) pair.second;
                qc7Var.getClass();
                lf3Var.k(intValue, qc7Var, h67Var);
                return;
            default:
                ad7Var.b.i.i(((Integer) pair.first).intValue(), (qc7) pair.second, h67Var);
                return;
        }
    }
}
