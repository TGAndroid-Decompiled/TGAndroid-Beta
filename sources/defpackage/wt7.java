package defpackage;

import android.util.SparseArray;
public final class wt7 {
    public final SparseArray a;
    public t44 b;

    public wt7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(t44 t44Var, int i, int i2) {
        int a = t44Var.a(i);
        SparseArray sparseArray = this.a;
        wt7 wt7Var = (wt7) sparseArray.get(a);
        if (wt7Var == null) {
            wt7Var = new wt7(1);
            sparseArray.put(t44Var.a(i), wt7Var);
        }
        if (i2 > i) {
            wt7Var.a(t44Var, i + 1, i2);
        } else {
            wt7Var.b = t44Var;
        }
    }
}
