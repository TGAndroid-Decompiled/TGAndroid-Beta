package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class w24 implements Runnable {
    public final byte a;
    public final j54 b;

    public w24(j54 j54Var, byte b) {
        this.a = b;
        this.b = j54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j54 j54Var = this.b;
        switch (b) {
            case 0:
                b34 b34Var = j54Var.x.R.H0;
                if (!b34Var.G) {
                    b34Var.d(true);
                    Utilities.B(new w24(j54Var, (byte) 1), new i54(j54Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = j54Var.r;
                ArrayList arrayList2 = j54Var.h;
                k54 k54Var = j54Var.x;
                p54 p54Var = k54Var.R;
                if (k54Var.N == j54Var.b) {
                    arrayList2.remove(arrayList);
                    k54Var.F = j54Var.c;
                    k54Var.G = j54Var.d;
                    k54Var.H = j54Var.e;
                    k54Var.I = j54Var.f;
                    k54Var.J = arrayList2;
                    k54Var.K = j54Var.n;
                    k54Var.L = new ArrayList(arrayList);
                    p54Var.H0.d(false);
                    lg9 adapter = p54Var.E0.getAdapter();
                    k54 k54Var2 = p54Var.A0;
                    if (adapter != k54Var2) {
                        p54Var.E0.setAdapter(k54Var2);
                    }
                    k54Var.f();
                    return;
                }
                return;
        }
    }
}
