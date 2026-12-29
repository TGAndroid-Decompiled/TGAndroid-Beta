package defpackage;

import java.util.Comparator;
public final class xe9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        ye9 ye9Var = (ye9) obj;
        ye9 ye9Var2 = (ye9) obj2;
        if (this.a >= 0) {
            boolean z = ye9Var.l;
            if (z != ye9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = ye9Var.P;
            if (z2 != ye9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = ye9Var.j) != (i4 = ye9Var2.j)) {
                return i3 - i4;
            } else {
                i = ye9Var.a.lastDrawnPosition;
                i2 = ye9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = ye9Var.l;
            if (z3 != ye9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = ye9Var.i;
            int i6 = ye9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = ye9Var.a.lastDrawnPosition;
            i2 = ye9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
