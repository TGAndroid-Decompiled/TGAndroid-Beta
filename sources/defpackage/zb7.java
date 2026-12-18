package defpackage;

import android.util.Pair;
public final class zb7 implements Runnable {
    public final byte a;
    public final cc7 b;
    public final Pair c;
    public final k57 d;

    public zb7(cc7 cc7Var, Pair pair, k57 k57Var, byte b) {
        this.a = b;
        this.b = cc7Var;
        this.c = pair;
        this.d = k57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k57 k57Var = this.d;
        Pair pair = this.c;
        cc7 cc7Var = this.b;
        switch (b) {
            case 0:
                je3 je3Var = cc7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                sb7 sb7Var = (sb7) pair.second;
                sb7Var.getClass();
                je3Var.k(intValue, sb7Var, k57Var);
                return;
            default:
                cc7Var.b.i.i(((Integer) pair.first).intValue(), (sb7) pair.second, k57Var);
                return;
        }
    }
}
