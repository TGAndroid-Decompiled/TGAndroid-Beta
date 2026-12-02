package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class y14 implements Runnable {
    public final byte a;
    public final l44 b;

    public y14(l44 l44Var, byte b) {
        this.a = b;
        this.b = l44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l44 l44Var = this.b;
        switch (b) {
            case 0:
                d24 d24Var = l44Var.x.R.H0;
                if (!d24Var.G) {
                    d24Var.d(true);
                    Utilities.B(new y14(l44Var, (byte) 1), new k44(l44Var, (byte) 0));
                    return;
                }
                return;
            default:
                ArrayList arrayList = l44Var.r;
                ArrayList arrayList2 = l44Var.h;
                m44 m44Var = l44Var.x;
                r44 r44Var = m44Var.R;
                if (m44Var.N == l44Var.b) {
                    arrayList2.remove(arrayList);
                    m44Var.F = l44Var.c;
                    m44Var.G = l44Var.d;
                    m44Var.H = l44Var.e;
                    m44Var.I = l44Var.f;
                    m44Var.J = arrayList2;
                    m44Var.K = l44Var.n;
                    m44Var.L = new ArrayList(arrayList);
                    r44Var.H0.d(false);
                    sc9 adapter = r44Var.E0.getAdapter();
                    m44 m44Var2 = r44Var.A0;
                    if (adapter != m44Var2) {
                        r44Var.E0.setAdapter(m44Var2);
                    }
                    m44Var.f();
                    return;
                }
                return;
        }
    }
}
