package defpackage;

import java.util.Comparator;
public final class yc9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        zc9 zc9Var = (zc9) obj;
        zc9 zc9Var2 = (zc9) obj2;
        if (this.a >= 0) {
            boolean z = zc9Var.l;
            if (z != zc9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = zc9Var.P;
            if (z2 != zc9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = zc9Var.j) != (i4 = zc9Var2.j)) {
                return i3 - i4;
            } else {
                i = zc9Var.a.lastDrawnPosition;
                i2 = zc9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = zc9Var.l;
            if (z3 != zc9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = zc9Var.i;
            int i6 = zc9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = zc9Var.a.lastDrawnPosition;
            i2 = zc9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
