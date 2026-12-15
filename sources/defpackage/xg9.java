package defpackage;

import android.util.SparseArray;
public final class xg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((wg9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final wg9 b(int i) {
        SparseArray sparseArray = this.a;
        wg9 wg9Var = (wg9) sparseArray.get(i);
        if (wg9Var == null) {
            wg9 wg9Var2 = new wg9();
            sparseArray.put(i, wg9Var2);
            return wg9Var2;
        }
        return wg9Var;
    }
}
