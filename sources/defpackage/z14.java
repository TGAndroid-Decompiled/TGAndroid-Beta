package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class z14 implements Runnable {
    public final byte a;
    public final m44 b;

    public z14(m44 m44Var, byte b) {
        this.a = b;
        this.b = m44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m44 m44Var = this.b;
        switch (b) {
            case 0:
                e24 e24Var = m44Var.x.R.H0;
                if (!e24Var.G) {
                    e24Var.d(true);
                    Utilities.B(new z14(m44Var, (byte) 1), new l44(m44Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = m44Var.r;
                ArrayList arrayList2 = m44Var.h;
                n44 n44Var = m44Var.x;
                s44 s44Var = n44Var.R;
                if (n44Var.N == m44Var.b) {
                    arrayList2.remove(arrayList);
                    n44Var.F = m44Var.c;
                    n44Var.G = m44Var.d;
                    n44Var.H = m44Var.e;
                    n44Var.I = m44Var.f;
                    n44Var.J = arrayList2;
                    n44Var.K = m44Var.n;
                    n44Var.L = new ArrayList(arrayList);
                    s44Var.H0.d(false);
                    sc9 adapter = s44Var.E0.getAdapter();
                    n44 n44Var2 = s44Var.A0;
                    if (adapter != n44Var2) {
                        s44Var.E0.setAdapter(n44Var2);
                    }
                    n44Var.f();
                    return;
                }
                return;
        }
    }
}
