package defpackage;

import android.util.SparseArray;
public final class xf9 implements Runnable {
    public final byte a;
    public final yf9 b;

    public xf9(yf9 yf9Var, byte b) {
        this.a = b;
        this.b = yf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yf9 yf9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = yf9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((bg9) sparseArray.valueAt(i)).getClass();
                    bg9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                eg9 eg9Var = yf9Var.r;
                if (eg9Var.E == yf9Var) {
                    eg9Var.p();
                    return;
                }
                return;
        }
    }
}
