package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
public final class xw4 {
    public final SparseArray a;

    public xw4(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                return;
            default:
                this.a = new SparseArray();
                return;
        }
    }

    public final ls6 a(ew4 ew4Var) {
        int i = ew4Var.a;
        SparseArray sparseArray = this.a;
        ww4 ww4Var = (ww4) sparseArray.get(i);
        if (ww4Var == null) {
            int i2 = ew4Var.b;
            int i3 = ew4Var.a;
            long j = ew4Var.d;
            String str = ew4Var.e;
            ww4Var = new ww4(ew4Var, new ls6(i2, i3, ew4Var.f, ew4Var.g, ew4Var.h, ew4Var.i, j, ew4Var.j, str, ew4Var.c));
            sparseArray.put(i3, ww4Var);
        }
        return ww4Var.b;
    }

    public final ew4 b(ls6 ls6Var) {
        ww4 ww4Var = (ww4) this.a.get(ls6Var.C);
        if (ww4Var != null && ww4Var.b == ls6Var) {
            return ww4Var.a;
        }
        return null;
    }

    public final void c(ex4 ex4Var, vw4 vw4Var) {
        boolean z;
        ew4 ew4Var;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            ww4 ww4Var = (ww4) this.a.valueAt(size);
            ew4 ew4Var2 = ww4Var.a;
            ew4 c = ex4Var.c(ew4Var2.a, ew4Var2.c);
            if (c == null) {
                c = ex4Var.c(ww4Var.a.a, !ew4Var.c);
            }
            if (c == null) {
                if (!vw4Var.c(ww4Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != ww4Var.a) {
                ls6 ls6Var = ww4Var.b;
                if (TextUtils.equals(ls6Var.I, c.e) && ls6Var.H == c.j && ls6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                ls6Var.B = c.b;
                ls6Var.D = c.d;
                ls6Var.I = c.e;
                ls6Var.J = c.f;
                ls6Var.E = c.g;
                ls6Var.F = c.h;
                ls6Var.G = c.i;
                ls6Var.H = c.j;
                if (z) {
                    synchronized (ls6Var) {
                        ls6Var.V = false;
                        ls6Var.W = false;
                        ls6Var.m = 0L;
                        ls6Var.P = 0L;
                        ls6Var.b = c.c;
                    }
                }
                ww4Var.a = c;
            } else {
                continue;
            }
        }
    }
}
