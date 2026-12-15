package defpackage;

import android.util.SparseArray;
public final class zg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((yg9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final yg9 b(int i) {
        SparseArray sparseArray = this.a;
        yg9 yg9Var = (yg9) sparseArray.get(i);
        if (yg9Var == null) {
            yg9 yg9Var2 = new yg9();
            sparseArray.put(i, yg9Var2);
            return yg9Var2;
        }
        return yg9Var;
    }
}
