package defpackage;

import android.util.SparseArray;
public final class we9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((ve9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final ve9 b(int i) {
        SparseArray sparseArray = this.a;
        ve9 ve9Var = (ve9) sparseArray.get(i);
        if (ve9Var == null) {
            ve9 ve9Var2 = new ve9();
            sparseArray.put(i, ve9Var2);
            return ve9Var2;
        }
        return ve9Var;
    }
}
