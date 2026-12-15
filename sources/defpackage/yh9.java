package defpackage;

import android.util.SparseArray;
public final class yh9 implements Runnable {
    public final byte a;
    public final zh9 b;

    public yh9(zh9 zh9Var, byte b) {
        this.a = b;
        this.b = zh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh9 zh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = zh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ci9) sparseArray.valueAt(i)).getClass();
                    ci9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                fi9 fi9Var = zh9Var.r;
                if (fi9Var.E == zh9Var) {
                    fi9Var.p();
                    return;
                }
                return;
        }
    }
}
