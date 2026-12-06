package defpackage;

import android.util.SparseArray;
public final class xk7 {
    public final SparseArray a;
    public yz3 b;

    public xk7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(yz3 yz3Var, int i, int i2) {
        int a = yz3Var.a(i);
        SparseArray sparseArray = this.a;
        xk7 xk7Var = (xk7) sparseArray.get(a);
        if (xk7Var == null) {
            xk7Var = new xk7(1);
            sparseArray.put(yz3Var.a(i), xk7Var);
        }
        if (i2 > i) {
            xk7Var.a(yz3Var, i + 1, i2);
        } else {
            xk7Var.b = yz3Var;
        }
    }
}
