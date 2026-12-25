package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class w64 implements Runnable {
    public final byte a;
    public final h94 b;

    public w64(h94 h94Var, byte b) {
        this.a = b;
        this.b = h94Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h94 h94Var = this.b;
        switch (b) {
            case 0:
                a74 a74Var = h94Var.x.U.K0;
                if (!a74Var.J) {
                    a74Var.d(true);
                    Utilities.B(new w64(h94Var, (byte) 1), new g94(h94Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = h94Var.r;
                ArrayList arrayList2 = h94Var.h;
                i94 i94Var = h94Var.x;
                n94 n94Var = i94Var.U;
                if (i94Var.Q == h94Var.b) {
                    arrayList2.remove(arrayList);
                    i94Var.I = h94Var.c;
                    i94Var.J = h94Var.d;
                    i94Var.K = h94Var.e;
                    i94Var.L = h94Var.f;
                    i94Var.M = arrayList2;
                    i94Var.N = h94Var.n;
                    i94Var.O = new ArrayList(arrayList);
                    n94Var.K0.d(false);
                    zn9 adapter = n94Var.H0.getAdapter();
                    i94 i94Var2 = n94Var.D0;
                    if (adapter != i94Var2) {
                        n94Var.H0.setAdapter(i94Var2);
                    }
                    i94Var.f();
                    return;
                }
                return;
        }
    }
}
