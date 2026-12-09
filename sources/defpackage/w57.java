package defpackage;

import android.util.Pair;
public final class w57 implements Runnable {
    public final byte a;
    public final x57 b;
    public final Pair c;

    public w57(x57 x57Var, Pair pair, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.b.i.I(((Integer) pair.first).intValue(), (n57) pair.second);
                return;
            default:
                x57Var.b.i.y(((Integer) pair.first).intValue(), (n57) pair.second);
                return;
        }
    }
}
