package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
public final class ww4 {
    public final SparseArray a;

    public ww4(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                return;
            default:
                this.a = new SparseArray();
                return;
        }
    }

    public final ks6 a(dw4 dw4Var) {
        int i = dw4Var.a;
        SparseArray sparseArray = this.a;
        vw4 vw4Var = (vw4) sparseArray.get(i);
        if (vw4Var == null) {
            int i2 = dw4Var.b;
            int i3 = dw4Var.a;
            long j = dw4Var.d;
            String str = dw4Var.e;
            vw4Var = new vw4(dw4Var, new ks6(i2, i3, dw4Var.f, dw4Var.g, dw4Var.h, dw4Var.i, j, dw4Var.j, str, dw4Var.c));
            sparseArray.put(i3, vw4Var);
        }
        return vw4Var.b;
    }

    public final dw4 b(ks6 ks6Var) {
        vw4 vw4Var = (vw4) this.a.get(ks6Var.C);
        if (vw4Var != null && vw4Var.b == ks6Var) {
            return vw4Var.a;
        }
        return null;
    }

    public final void c(dx4 dx4Var, uw4 uw4Var) {
        boolean z;
        dw4 dw4Var;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            vw4 vw4Var = (vw4) this.a.valueAt(size);
            dw4 dw4Var2 = vw4Var.a;
            dw4 c = dx4Var.c(dw4Var2.a, dw4Var2.c);
            if (c == null) {
                c = dx4Var.c(vw4Var.a.a, !dw4Var.c);
            }
            if (c == null) {
                if (!uw4Var.c(vw4Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != vw4Var.a) {
                ks6 ks6Var = vw4Var.b;
                if (TextUtils.equals(ks6Var.I, c.e) && ks6Var.H == c.j && ks6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                ks6Var.B = c.b;
                ks6Var.D = c.d;
                ks6Var.I = c.e;
                ks6Var.J = c.f;
                ks6Var.E = c.g;
                ks6Var.F = c.h;
                ks6Var.G = c.i;
                ks6Var.H = c.j;
                if (z) {
                    synchronized (ks6Var) {
                        ks6Var.V = false;
                        ks6Var.W = false;
                        ks6Var.m = 0L;
                        ks6Var.P = 0L;
                        ks6Var.b = c.c;
                    }
                }
                vw4Var.a = c;
            } else {
                continue;
            }
        }
    }
}
