package defpackage;

import android.util.SparseArray;
public final class wg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((vg9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final vg9 b(int i) {
        SparseArray sparseArray = this.a;
        vg9 vg9Var = (vg9) sparseArray.get(i);
        if (vg9Var == null) {
            vg9 vg9Var2 = new vg9();
            sparseArray.put(i, vg9Var2);
            return vg9Var2;
        }
        return vg9Var;
    }
}
