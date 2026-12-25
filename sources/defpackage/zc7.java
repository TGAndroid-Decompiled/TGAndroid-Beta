package defpackage;

import android.util.Pair;
public final class zc7 implements Runnable {
    public final byte a;
    public final ad7 b;
    public final Pair c;

    public zc7(ad7 ad7Var, Pair pair, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                ad7Var.b.i.J(((Integer) pair.first).intValue(), (qc7) pair.second);
                return;
            default:
                ad7Var.b.i.z(((Integer) pair.first).intValue(), (qc7) pair.second);
                return;
        }
    }
}
