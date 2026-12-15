package defpackage;

import android.util.SparseArray;
public final class xh9 implements Runnable {
    public final byte a;
    public final yh9 b;

    public xh9(yh9 yh9Var, byte b) {
        this.a = b;
        this.b = yh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh9 yh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = yh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((bi9) sparseArray.valueAt(i)).getClass();
                    bi9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                ei9 ei9Var = yh9Var.r;
                if (ei9Var.E == yh9Var) {
                    ei9Var.p();
                    return;
                }
                return;
        }
    }
}
