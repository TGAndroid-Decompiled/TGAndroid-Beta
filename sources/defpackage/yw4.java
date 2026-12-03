package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
public final class yw4 {
    public final SparseArray a;

    public yw4(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                return;
            default:
                this.a = new SparseArray();
                return;
        }
    }

    public final ms6 a(fw4 fw4Var) {
        int i = fw4Var.a;
        SparseArray sparseArray = this.a;
        xw4 xw4Var = (xw4) sparseArray.get(i);
        if (xw4Var == null) {
            int i2 = fw4Var.b;
            int i3 = fw4Var.a;
            long j = fw4Var.d;
            String str = fw4Var.e;
            xw4Var = new xw4(fw4Var, new ms6(i2, i3, fw4Var.f, fw4Var.g, fw4Var.h, fw4Var.i, j, fw4Var.j, str, fw4Var.c));
            sparseArray.put(i3, xw4Var);
        }
        return xw4Var.b;
    }

    public final fw4 b(ms6 ms6Var) {
        xw4 xw4Var = (xw4) this.a.get(ms6Var.C);
        if (xw4Var != null && xw4Var.b == ms6Var) {
            return xw4Var.a;
        }
        return null;
    }

    public final void c(fx4 fx4Var, ww4 ww4Var) {
        boolean z;
        fw4 fw4Var;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            xw4 xw4Var = (xw4) this.a.valueAt(size);
            fw4 fw4Var2 = xw4Var.a;
            fw4 c = fx4Var.c(fw4Var2.a, fw4Var2.c);
            if (c == null) {
                c = fx4Var.c(xw4Var.a.a, !fw4Var.c);
            }
            if (c == null) {
                if (!ww4Var.c(xw4Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != xw4Var.a) {
                ms6 ms6Var = xw4Var.b;
                if (TextUtils.equals(ms6Var.I, c.e) && ms6Var.H == c.j && ms6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                ms6Var.B = c.b;
                ms6Var.D = c.d;
                ms6Var.I = c.e;
                ms6Var.J = c.f;
                ms6Var.E = c.g;
                ms6Var.F = c.h;
                ms6Var.G = c.i;
                ms6Var.H = c.j;
                if (z) {
                    synchronized (ms6Var) {
                        ms6Var.V = false;
                        ms6Var.W = false;
                        ms6Var.m = 0L;
                        ms6Var.P = 0L;
                        ms6Var.b = c.c;
                    }
                }
                xw4Var.a = c;
            } else {
                continue;
            }
        }
    }
}
